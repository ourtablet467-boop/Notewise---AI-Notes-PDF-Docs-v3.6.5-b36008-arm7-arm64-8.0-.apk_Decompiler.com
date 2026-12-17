package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f47628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final char f47629f;

    public o0(d dVar, char c8) {
        this.f47628e = dVar;
        this.f47629f = c8;
    }

    @Override // z60.d
    public final h d(a2 a2Var) {
        h hVarD = this.f47628e.d(a2Var);
        n2 n2Var = new n2();
        n2Var.b(hVarD);
        n2Var.f47546d = 0.0f;
        char c8 = this.f47629f;
        if (c8 == 'l') {
            hVarD.f47549g = -hVarD.f47546d;
            return n2Var;
        }
        if (c8 != 'r') {
            hVarD.f47549g = (-hVarD.f47546d) / 2.0f;
            return n2Var;
        }
        hVarD.f47549g = 0.0f;
        return n2Var;
    }
}
