package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d1 extends h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h f47483j;
    public final n2 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h f47484l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f47485m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f47486n;

    public d1(h hVar, n2 n2Var, h hVar2, float f10, boolean z5) {
        super(null, null);
        this.f47483j = hVar;
        this.k = n2Var;
        this.f47484l = hVar2;
        this.f47485m = f10;
        this.f47486n = z5;
        this.f47546d = hVar.f47546d;
        float f11 = 0.0f;
        this.f47547e = hVar.f47547e + (z5 ? n2Var.f47546d : 0.0f) + ((!z5 || hVar2 == null) ? 0.0f : hVar2.f47547e + hVar2.f47548f + f10);
        float f12 = hVar.f47548f + (z5 ? 0.0f : n2Var.f47546d);
        if (!z5 && hVar2 != null) {
            f11 = hVar2.f47547e + hVar2.f47548f + f10;
        }
        this.f47548f = f12 + f11;
    }

    @Override // z60.h
    public final void c(w70.a aVar, float f10, float f11) {
        double d11;
        h hVar = this.f47483j;
        hVar.c(aVar, f10, f11);
        float f12 = f11 - hVar.f47547e;
        n2 n2Var = this.k;
        float f13 = f12 - n2Var.f47546d;
        float f14 = n2Var.f47547e + n2Var.f47548f;
        n2Var.f47548f = f14;
        n2Var.f47547e = 0.0f;
        float f15 = this.f47485m;
        h hVar2 = this.f47484l;
        boolean z5 = this.f47486n;
        if (z5) {
            d11 = 0.75d;
            double d12 = ((double) (f14 + 0.0f)) * 0.75d;
            y70.a aVarD = aVar.d();
            aVar.i(d12 + ((double) f10), f13);
            aVar.f44090c.rotate((float) Math.toDegrees(1.5707963267948966d));
            n2Var.c(aVar, 0.0f, 0.0f);
            aVar.h(aVarD);
            if (hVar2 != null) {
                hVar2.c(aVar, f10, (f13 - f15) - hVar2.f47548f);
            }
        } else {
            d11 = 0.75d;
        }
        float f16 = f11 + hVar.f47548f;
        if (z5) {
            return;
        }
        double d13 = ((double) (n2Var.f47547e + n2Var.f47548f)) * d11;
        y70.a aVarD2 = aVar.d();
        aVar.i(d13 + ((double) f10), f16);
        aVar.f44090c.rotate((float) Math.toDegrees(1.5707963267948966d));
        n2Var.c(aVar, 0.0f, 0.0f);
        aVar.h(aVarD2);
        float f17 = f16 + n2Var.f47546d;
        if (hVar2 != null) {
            hVar2.c(aVar, f10, f17 + f15 + hVar2.f47547e);
        }
    }

    @Override // z60.h
    public final int d() {
        return this.f47483j.d();
    }
}
