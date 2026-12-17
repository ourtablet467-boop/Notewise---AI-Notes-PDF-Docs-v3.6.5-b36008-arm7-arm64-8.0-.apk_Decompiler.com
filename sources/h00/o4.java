package h00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class o4 extends f00.e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f00.a f21242g = new f00.a("io.grpc.internal.RetryingNameResolver.RESOLUTION_RESULT_LISTENER_KEY");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f00.e f21243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f21244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f00.n1 f21245f;

    public o4(q0 q0Var, h hVar, f00.n1 n1Var) {
        this.f21243d = q0Var;
        this.f21244e = hVar;
        this.f21245f = n1Var;
    }

    @Override // f00.e
    public String j() {
        return this.f21243d.j();
    }

    @Override // f00.e
    public final void o() {
        this.f21243d.o();
    }

    @Override // f00.e
    public final void q() {
        this.f21243d.q();
        h hVar = this.f21244e;
        f00.n1 n1Var = hVar.f21084b;
        n1Var.g();
        n1Var.execute(new ae.q(hVar, 27));
    }

    @Override // f00.e
    public final void r(f00.x xVar) {
        this.f21243d.r(new n4(this, xVar));
    }

    public final String toString() {
        ae.s sVarX = tc.b.x(this);
        sVarX.d(this.f21243d, "delegate");
        return sVarX.toString();
    }
}
