package t2;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.media.AudioDescriptor;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.SelectGesture;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.concurrent.ScheduledExecutorService;
import na.wh;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements n2.i, q8.h, sd.e, cf.s, i8.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39569b;

    public /* synthetic */ f(int i11) {
        this.f39569b = i11;
    }

    public static /* bridge */ /* synthetic */ ImageDecoder.Source a(Object obj) {
        return (ImageDecoder.Source) obj;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor d(Object obj) {
        return (AudioDescriptor) obj;
    }

    public static /* bridge */ /* synthetic */ boolean e(Object obj) {
        return obj instanceof SelectGesture;
    }

    public static /* bridge */ /* synthetic */ boolean g(Object obj) {
        return obj instanceof DeleteGesture;
    }

    @Override // cf.s
    public void b(Object obj) {
    }

    @Override // q8.h
    public void c(Exception exc) {
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // sd.e
    public Object f(lo.z zVar) {
        switch (this.f39569b) {
            case 8:
                return (ScheduledExecutorService) ExecutorsRegistrar.f9534a.get();
            case 9:
                return (ScheduledExecutorService) ExecutorsRegistrar.f9536c.get();
            case 10:
                return (ScheduledExecutorService) ExecutorsRegistrar.f9535b.get();
            default:
                sd.l lVar = ExecutorsRegistrar.f9534a;
                return td.j.f40260b;
        }
    }

    @Override // i8.g
    public Object get() {
        boolean z5 = false;
        if (Build.VERSION.SDK_INT == 34) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ALPHA_8);
            Bitmap bitmapCopy = bitmapCreateBitmap.copy(Bitmap.Config.HARDWARE, false);
            bitmapCreateBitmap.recycle();
            if (bitmapCopy == null) {
                z5 = true;
            }
            Log.isLoggable("GainmapWorkaroundCalc", 2);
            if (bitmapCopy != null) {
                bitmapCopy.recycle();
            }
        }
        return Boolean.valueOf(z5);
    }

    @Override // n2.i
    public void invoke(Object obj) {
        long jP;
        s5.e eVar;
        r2.b0 b0Var;
        e3.n nVar;
        switch (this.f39569b) {
            case 1:
                c0 c0Var = (c0) obj;
                e0 e0Var = c0Var.f39532b;
                if (c0Var.equals(e0Var.f39553j) && e0Var.f39556n != null) {
                    p7.f fVar = e0Var.f39558p;
                    int i11 = fVar.f34424b;
                    if (i11 != -1) {
                        long j11 = ((k) fVar.f34427e).f39636f / i11;
                        v vVar = e0Var.f39562t;
                        vVar.getClass();
                        jP = n2.d0.P(vVar.f39681a.getSampleRate(), j11);
                    } else {
                        jP = -9223372036854775807L;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - e0Var.W;
                    s5.e eVar2 = e0Var.f39556n;
                    int i12 = ((k) e0Var.f39558p.f34427e).f39636f;
                    long jW = n2.d0.W(jP);
                    wh whVar = ((h0) eVar2.f38932c).h1;
                    Handler handler = (Handler) whVar.f30604c;
                    if (handler != null) {
                        handler.post(new m(whVar, i12, jW, jElapsedRealtime));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                c0 c0Var2 = (c0) obj;
                c0Var2.getClass();
                e0.f39541c0.getAndDecrement();
                s5.e eVar3 = c0Var2.f39532b.f39556n;
                if (eVar3 != null) {
                    int i13 = c0Var2.f39531a.f39631a;
                    f0 f0Var = new f0();
                    wh whVar2 = ((h0) eVar3.f38932c).h1;
                    Handler handler2 = (Handler) whVar2.f30604c;
                    if (handler2 != null) {
                        handler2.post(new m(whVar2, f0Var, 0));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                c0 c0Var3 = (c0) obj;
                e0 e0Var2 = c0Var3.f39532b;
                if (c0Var3.equals(e0Var2.f39553j) && (eVar = e0Var2.f39556n) != null && e0Var2.O && (b0Var = ((h0) eVar.f38932c).J) != null) {
                    b0Var.a();
                    return;
                }
                return;
            case 4:
                c0 c0Var4 = (c0) obj;
                e0 e0Var3 = c0Var4.f39532b;
                if (c0Var4.equals(e0Var3.f39553j) && e0Var3.M) {
                    e0Var3.N = true;
                    return;
                }
                return;
            default:
                s5.e eVar4 = ((a0) obj).f39520a.f39556n;
                if (eVar4 != null) {
                    h0 h0Var = (h0) eVar4.f38932c;
                    synchronized (h0Var.f37227b) {
                        nVar = h0Var.f37243s;
                        break;
                    }
                    if (nVar != null) {
                        synchronized (nVar.f17684d) {
                            nVar.f17687g.getClass();
                            break;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
