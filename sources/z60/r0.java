package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f47672e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f47673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f47674g;

    public r0(int i11, d dVar) {
        this.f47673f = i11;
        this.f47674g = dVar;
    }

    @Override // z60.d
    public final h d(a2 a2Var) {
        switch (this.f47672e) {
            case 0:
                a2 a2VarB = a2Var.b(((r) a2Var.f47438d).b());
                ((r) a2VarB.f47438d).f47667b = false;
                int i11 = a2VarB.f47437c;
                a2VarB.f47437c = this.f47673f;
                h hVarD = this.f47674g.d(a2VarB);
                a2VarB.f47437c = i11;
                return hVarD;
            default:
                int i12 = a2Var.f47437c;
                a2Var.f47437c = this.f47673f;
                h hVarD2 = this.f47674g.d(a2Var);
                a2Var.f47437c = i12;
                return hVarD2;
        }
    }

    public r0(d dVar, int i11) {
        this.f47674g = dVar;
        this.f47673f = i11;
    }
}
