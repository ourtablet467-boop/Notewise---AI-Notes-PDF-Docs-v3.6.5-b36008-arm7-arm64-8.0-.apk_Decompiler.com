package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class z extends n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f47753f;

    public z(m mVar) {
        this.f47753f = mVar;
    }

    @Override // z60.d
    public final h d(a2 a2Var) {
        b2 b2Var = a2Var.f47438d;
        return new l(((r) b2Var).f(this.f47753f, a2Var.f47437c));
    }

    @Override // z60.n
    public final m g(b2 b2Var) {
        return this.f47753f;
    }
}
