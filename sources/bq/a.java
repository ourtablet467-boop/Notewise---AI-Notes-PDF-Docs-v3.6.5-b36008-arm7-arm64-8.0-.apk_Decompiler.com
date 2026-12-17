package bq;

import android.content.Context;
import android.os.Build;
import com.yygg.note.app.jni.smoothmotion.SmoothMotionJNI;
import com.yygg.note.app.note.sketchengine.motion.data.SimpleMotionData;
import java.lang.ref.Reference;
import na.kd;
import pu.b0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3351b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f3352c = Float.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f3353d = Float.MIN_VALUE;

    public a(Context context) {
        this.f3350a = SmoothMotionJNI.createInkStrokeModeler(context);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0075 A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:20:0x0060, B:23:0x0066, B:24:0x0075, B:25:0x0086), top: B:63:0x0056 }] */
    public final SimpleMotionData[] a(int i11, float f10, float f11, float f12, double d11, boolean z5, int i12) {
        SimpleMotionData[] simpleMotionDataArrSmoothMotionDown;
        boolean z11 = i11 == 0;
        long j11 = this.f3350a;
        if (!z11 && !this.f3351b) {
            SmoothMotionJNI.resetInkStrokeModeler(j11, z5, ((Integer) b0.f35677f.clamp(Integer.valueOf(i12))).intValue());
            this.f3351b = false;
            this.f3352c = Float.MIN_VALUE;
            this.f3353d = Float.MIN_VALUE;
            return SimpleMotionData.EMPTY_ARRAY;
        }
        if (z11) {
            SmoothMotionJNI.resetInkStrokeModeler(j11, z5, ((Integer) b0.f35677f.clamp(Integer.valueOf(i12))).intValue());
            this.f3351b = false;
            this.f3352c = Float.MIN_VALUE;
            this.f3353d = Float.MIN_VALUE;
        }
        try {
            if (i11 == 0) {
                this.f3351b = true;
                simpleMotionDataArrSmoothMotionDown = SmoothMotionJNI.smoothMotionDown(this.f3350a, f10, f11, f12, d11);
            } else if (i11 == 1) {
                this.f3351b = false;
                simpleMotionDataArrSmoothMotionDown = SmoothMotionJNI.smoothMotionUp(this.f3350a, f10, f11, f12, d11);
            } else if (i11 == 2) {
                simpleMotionDataArrSmoothMotionDown = SmoothMotionJNI.smoothMotionMove(this.f3350a, f10, f11, f12, d11);
            } else if (i11 != 3) {
                simpleMotionDataArrSmoothMotionDown = SimpleMotionData.EMPTY_ARRAY;
            } else {
                this.f3351b = false;
                simpleMotionDataArrSmoothMotionDown = SmoothMotionJNI.smoothMotionUp(this.f3350a, f10, f11, f12, d11);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                Reference.reachabilityFence(this);
            }
            if (i11 == 2 || i11 == 1) {
                int i13 = 0;
                int i14 = 0;
                while (i13 < simpleMotionDataArrSmoothMotionDown.length) {
                    SimpleMotionData simpleMotionData = simpleMotionDataArrSmoothMotionDown[i13];
                    boolean z12 = this.f3352c == Float.MIN_VALUE || this.f3353d == Float.MIN_VALUE || kd.e(simpleMotionData.x(), simpleMotionData.y(), this.f3352c, this.f3353d) > 0.20000000298023224d;
                    boolean z13 = i11 == 1 && i13 == simpleMotionDataArrSmoothMotionDown.length - 1;
                    if (z12 || z13) {
                        simpleMotionDataArrSmoothMotionDown[i14] = simpleMotionDataArrSmoothMotionDown[i13];
                        i14++;
                        this.f3352c = simpleMotionData.x();
                        this.f3353d = simpleMotionData.y();
                    }
                    i13++;
                }
                if (i14 < simpleMotionDataArrSmoothMotionDown.length) {
                    SimpleMotionData[] simpleMotionDataArr = new SimpleMotionData[i14];
                    System.arraycopy(simpleMotionDataArrSmoothMotionDown, 0, simpleMotionDataArr, 0, i14);
                    simpleMotionDataArrSmoothMotionDown = simpleMotionDataArr;
                }
            }
            if (simpleMotionDataArrSmoothMotionDown.length > 0) {
                SimpleMotionData simpleMotionData2 = simpleMotionDataArrSmoothMotionDown[simpleMotionDataArrSmoothMotionDown.length - 1];
                this.f3352c = simpleMotionData2.x();
                this.f3353d = simpleMotionData2.y();
            }
            return simpleMotionDataArrSmoothMotionDown;
        } catch (Throwable th2) {
            if (Build.VERSION.SDK_INT >= 28) {
                Reference.reachabilityFence(this);
            }
            throw th2;
        }
    }

    public final void finalize() throws Throwable {
        SmoothMotionJNI.destroyInkStrokeModeler(this.f3350a);
        super.finalize();
    }
}
