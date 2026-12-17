package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class o2 extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f47634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f47635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f47636g;

    @Override // z60.d
    public final h d(a2 a2Var) {
        int i11 = this.f47636g;
        if (i11 == 0) {
            return new g0(0.0f, 0.0f, 0.0f, 0.0f);
        }
        float fH = ((r) a2Var.f47438d).h(a2Var.f47437c);
        k0 k0Var = new k0(this.f47634e, fH, this.f47635f);
        g0 g0Var = new g0(fH * 2.0f, 0.0f, 0.0f, 0.0f);
        j0 j0Var = new j0((w70.b) null, (w70.b) null, 0);
        for (int i12 = 0; i12 < i11 - 1; i12++) {
            j0Var.b(k0Var);
            j0Var.b(g0Var);
        }
        if (i11 > 0) {
            j0Var.b(k0Var);
        }
        return j0Var;
    }
}
