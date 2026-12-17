package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class m1 extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f47608e;

    public m1(d dVar) {
        this.f47608e = dVar;
    }

    @Override // z60.d
    public final h d(a2 a2Var) {
        d dVar = this.f47608e;
        if (dVar == null) {
            return new g0(0.0f, 0.0f, 0.0f, 0.0f);
        }
        a2 a2VarB = a2Var.b(((r) a2Var.f47438d).b());
        ((r) a2VarB.f47438d).f47667b = true;
        return dVar.d(a2VarB);
    }
}
