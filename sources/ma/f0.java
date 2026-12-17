package ma;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f28739a;

    public f0(g0 g0Var) {
        this.f28739a = g0Var;
    }

    @Override // ma.g0
    public final Object a(k2 k2Var) {
        if (k2Var.b1() != 9) {
            return this.f28739a.a(k2Var);
        }
        k2Var.X0();
        return null;
    }

    public final String toString() {
        return df.f.l("NullSafeTypeAdapter[", this.f28739a.toString(), "]");
    }
}
