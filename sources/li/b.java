package li;

import android.content.Context;
import android.os.Build;
import com.miui.penengine.estimate.MiuiMotionEventInfo;
import com.miui.penengine.facade.algorithm.JNIPathEstimateInterface;
import j3.i0;
import java.util.Iterator;
import java.util.List;
import na.pb;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile b f27717e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i0 f27718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f27720d;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static b c() {
        if (f27717e == null) {
            synchronized (b.class) {
                try {
                    if (f27717e == null) {
                        b bVar = new b();
                        bVar.f27719c = false;
                        bVar.f27720d = false;
                        f27717e = bVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f27717e;
    }

    @Override // li.c
    public final boolean a() {
        boolean zIsEstimateSystemSoEnable = JNIPathEstimateInterface.isEstimateSystemSoEnable();
        String str = Build.DEVICE;
        boolean z5 = false;
        if (str != null && !str.isEmpty()) {
            for (int i11 = 0; i11 < 5; i11++) {
                if (pb.f30482a[i11].equals(str)) {
                    if (zIsEstimateSystemSoEnable) {
                        z5 = true;
                    }
                }
            }
        }
        this.f27720d = z5;
        return z5;
    }

    @Override // li.c
    public final void b(Context context) {
        if (this.f27719c) {
            return;
        }
        i0 i0Var = new i0(context, 10);
        this.f27718b = i0Var;
        mi.e eVar = (mi.e) i0Var.f24618c;
        eVar.getClass();
        eVar.f29239b = Math.min(12.0f, (((37 * 0.85f) / 50.0f) + 0.15f) * 12.0f);
        this.f27719c = true;
    }

    @Override // li.c
    public final void d(float f10) {
    }

    @Override // li.c
    public final int g(List list, List list2) {
        mi.c[] cVarArrB;
        if (!this.f27719c) {
            return -1;
        }
        if (!this.f27720d) {
            return -4;
        }
        if (list == null || list.isEmpty() || list2 == null) {
            return -2;
        }
        Iterator it = list.iterator();
        while (true) {
            ki.c cVar = null;
            cVarArrB = null;
            if (!it.hasNext()) {
                break;
            }
            MiuiMotionEventInfo miuiMotionEventInfo = (MiuiMotionEventInfo) it.next();
            if (miuiMotionEventInfo != null) {
                cVar = new ki.c(miuiMotionEventInfo.getX(), miuiMotionEventInfo.getY(), miuiMotionEventInfo.getTime(), miuiMotionEventInfo.getPressure(), miuiMotionEventInfo.getOrientation(), miuiMotionEventInfo.getTilt(), miuiMotionEventInfo.isHistoryPoint(), miuiMotionEventInfo.getMotionAction());
            }
            if (cVar != null) {
                i0 i0Var = this.f27718b;
                i0Var.getClass();
                try {
                    ((mi.e) i0Var.f24618c).a(cVar);
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            it = it;
        }
        i0 i0Var2 = this.f27718b;
        i0Var2.getClass();
        try {
            cVarArrB = ((mi.e) i0Var2.f24618c).b();
        } catch (Exception e11) {
            e11.getMessage();
        }
        if (cVarArrB == null) {
            return -3;
        }
        list2.clear();
        MiuiMotionEventInfo miuiMotionEventInfo2 = (MiuiMotionEventInfo) list.get(list.size() - 1);
        for (mi.c cVar2 : cVarArrB) {
            float f10 = cVar2.f29221a;
            long j11 = cVar2.f29223c;
            float f11 = cVar2.f29222b;
            MiuiMotionEventInfo miuiMotionEventInfo3 = new MiuiMotionEventInfo(f10, f11, j11);
            if (miuiMotionEventInfo3.distanceTo(miuiMotionEventInfo2) > 300.0f) {
                miuiMotionEventInfo3.getX();
                miuiMotionEventInfo3.getY();
            } else {
                list2.add(new MiuiMotionEventInfo(cVar2.f29221a, f11, j11));
            }
        }
        return 0;
    }
}
