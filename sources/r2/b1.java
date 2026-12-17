package r2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b1 extends b3.q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k2.s0 f37253c;

    public b1(k2.t0 t0Var) {
        super(t0Var);
        this.f37253c = new k2.s0();
    }

    @Override // b3.q, k2.t0
    public final k2.r0 f(int i11, k2.r0 r0Var, boolean z5) {
        k2.t0 t0Var = this.f2263b;
        k2.r0 r0VarF = t0Var.f(i11, r0Var, z5);
        if (t0Var.m(r0VarF.f25574c, this.f37253c, 0L).a()) {
            r0VarF.h(r0Var.f25572a, r0Var.f25573b, r0Var.f25574c, r0Var.f25575d, r0Var.f25576e, k2.d.f25459c, true);
            return r0VarF;
        }
        r0VarF.f25577f = true;
        return r0VarF;
    }
}
