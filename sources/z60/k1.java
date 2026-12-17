package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k1 extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f47576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f47577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f47578g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f47579h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f47580i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f47581j;
    public final float k;

    public k1(d dVar, int i11, float f10, int i12, float f11, int i13, float f12) {
        this.f47576e = dVar;
        this.f47577f = i11;
        this.f47580i = f10;
        this.f47578g = i12;
        this.f47581j = f11;
        this.f47579h = i13;
        this.k = f12;
    }

    @Override // z60.d
    public final h d(a2 a2Var) {
        h hVarD = this.f47576e.d(a2Var);
        int i11 = this.f47577f;
        if (i11 == -1) {
            hVarD.f47549g = 0.0f;
        } else {
            hVarD.f47549g = y1.h(i11, a2Var) * (-this.f47580i);
        }
        int i12 = this.f47578g;
        if (i12 == -1) {
            return hVarD;
        }
        j0 j0Var = new j0(hVarD);
        j0Var.f47547e = y1.h(i12, a2Var) * this.f47581j;
        int i13 = this.f47579h;
        if (i13 == -1) {
            j0Var.f47548f = 0.0f;
            return j0Var;
        }
        j0Var.f47548f = y1.h(i13, a2Var) * this.k;
        return j0Var;
    }

    @Override // z60.d
    public final int e() {
        return this.f47576e.e();
    }

    @Override // z60.d
    public final int f() {
        return this.f47576e.f();
    }
}
