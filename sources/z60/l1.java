package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l1 extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f47594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f47595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f47596g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f47597h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f47598i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f47599j;

    @Override // z60.d
    public final h d(a2 a2Var) {
        float fH;
        float f10;
        double dMin;
        double d11;
        double d12;
        float f11 = this.f47598i;
        float f12 = this.f47597h;
        int i11 = this.f47596g;
        h hVarD = this.f47594e.d(a2Var);
        int i12 = this.f47595f;
        if (i12 == -1 && i11 == -1) {
            return hVarD;
        }
        if (i12 != -1 && i11 != -1) {
            double dH = (y1.h(i12, a2Var) * f12) / hVarD.f47546d;
            double dH2 = (y1.h(i11, a2Var) * f11) / hVarD.f47547e;
            if (this.f47599j) {
                dMin = Math.min(dH, dH2);
            } else {
                d11 = dH2;
                d12 = dH;
            }
            return new t1(hVarD, d12, d11);
        }
        if (i12 == -1 || i11 != -1) {
            fH = y1.h(i11, a2Var) * f11;
            f10 = hVarD.f47547e;
        } else {
            fH = y1.h(i12, a2Var) * f12;
            f10 = hVarD.f47546d;
        }
        dMin = fH / f10;
        d12 = dMin;
        d11 = d12;
        return new t1(hVarD, d12, d11);
    }

    @Override // z60.d
    public final int e() {
        return this.f47594e.e();
    }

    @Override // z60.d
    public final int f() {
        return this.f47594e.f();
    }
}
