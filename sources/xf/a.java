package xf;

import dg.g;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final vf.a f45243c = vf.a.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f45244b;

    public a(g gVar) {
        this.f45244b = gVar;
    }

    @Override // xf.e
    public final boolean a() {
        vf.a aVar = f45243c;
        g gVar = this.f45244b;
        if (gVar == null || !gVar.v() || !gVar.t() || !gVar.u()) {
            aVar.f();
        } else {
            if (!gVar.s() || (gVar.q().p() && gVar.q().q())) {
                return true;
            }
            aVar.f();
        }
        aVar.f();
        return false;
    }
}
