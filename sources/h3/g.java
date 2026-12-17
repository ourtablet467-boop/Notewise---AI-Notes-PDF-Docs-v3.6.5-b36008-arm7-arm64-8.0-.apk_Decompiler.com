package h3;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import k2.e1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g implements i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f21610b;

    public g(k kVar) {
        this.f21610b = kVar;
    }

    @Override // h3.i0
    public final void a(e1 e1Var) {
    }

    @Override // h3.i0
    public final void b() {
        k kVar = this.f21610b;
        Surface surface = kVar.f21647y1;
        if (surface != null) {
            gf.h hVar = kVar.f21631i1;
            Handler handler = (Handler) hVar.f20505c;
            if (handler != null) {
                handler.post(new g0(hVar, surface, SystemClock.elapsedRealtime(), 0));
            }
            kVar.B1 = true;
        }
    }

    @Override // h3.i0
    public final void c() {
        k kVar = this.f21610b;
        if (kVar.f21647y1 != null) {
            kVar.S0(0, 1);
        }
    }

    @Override // h3.i0
    public final void d() {
        r2.b0 b0Var = this.f21610b.J;
        if (b0Var != null) {
            b0Var.a();
        }
    }
}
