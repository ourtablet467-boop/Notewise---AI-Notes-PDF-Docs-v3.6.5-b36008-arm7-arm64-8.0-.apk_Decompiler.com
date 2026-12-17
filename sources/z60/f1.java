package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f1 extends d implements p1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q1 f47519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f47520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f47521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f47522h;

    public f1(d dVar, boolean z5, boolean z11, boolean z12) {
        this.f47520f = true;
        this.f47521g = true;
        this.f47522h = true;
        if (dVar == null) {
            this.f47519e = new q1();
        } else {
            this.f47519e = new q1(dVar);
        }
        this.f47520f = z5;
        this.f47521g = z11;
        this.f47522h = z12;
    }

    @Override // z60.p1
    public final void a(c3.c cVar) {
        this.f47519e.f47655g = cVar;
    }

    @Override // z60.d
    public final h d(a2 a2Var) {
        h hVarD = this.f47519e.d(a2Var);
        return new g0(this.f47520f ? hVarD.f47546d : 0.0f, this.f47521g ? hVarD.f47547e : 0.0f, this.f47522h ? hVarD.f47548f : 0.0f, hVarD.f47549g);
    }

    @Override // z60.d
    public final int e() {
        return this.f47519e.e();
    }

    @Override // z60.d
    public final int f() {
        return this.f47519e.f();
    }
}
