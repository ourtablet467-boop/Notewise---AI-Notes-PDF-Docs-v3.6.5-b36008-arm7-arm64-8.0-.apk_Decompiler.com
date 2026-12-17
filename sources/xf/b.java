package xf;

import dg.o;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f45245b;

    public b(o oVar) {
        this.f45245b = oVar;
    }

    @Override // xf.e
    public final boolean a() {
        o oVar = this.f45245b;
        if (!oVar.u() || (oVar.q() <= 0 && oVar.p() <= 0 && (!oVar.t() || !oVar.s().p()))) {
            return false;
        }
        return true;
    }
}
