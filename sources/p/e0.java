package p;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends r1 {
    public final /* synthetic */ j0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ m0 f33784l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(m0 m0Var, m0 m0Var2, j0 j0Var) {
        super(m0Var2);
        this.f33784l = m0Var;
        this.k = j0Var;
    }

    @Override // p.r1
    public final o.a0 b() {
        return this.k;
    }

    @Override // p.r1
    public final boolean c() {
        m0 m0Var = this.f33784l;
        if (!m0Var.getInternalPopup().a()) {
            m0Var.f33867g.n(m0Var.getTextDirection(), m0Var.getTextAlignment());
        }
        return true;
    }
}
