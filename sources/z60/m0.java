package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class m0 extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f47605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f47606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c2 f47607g;

    public m0(String str, int i11) {
        this.f47605e = str;
        this.f47606f = i11;
    }

    @Override // z60.d
    public final h d(a2 a2Var) {
        c2 c2Var = this.f47607g;
        String str = this.f47605e;
        if (c2Var == null) {
            return new n0(str, this.f47606f, r.m(a2Var.f47437c), n0.f47615l);
        }
        r rVar = (r) a2Var.f47438d;
        return new n0(str, (rVar.f47670e ? 2 : 0) | (rVar.f47666a ? 1 : 0), r.m(a2Var.f47437c), rVar.f47668c ? new w6.c("SansSerif") : new w6.c("Serif"));
    }

    public m0(String str, c2 c2Var) {
        this(str, 0);
        this.f47607g = c2Var;
    }
}
