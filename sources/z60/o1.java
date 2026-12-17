package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class o1 extends h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final double f47630j;
    public final h k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f47631l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f47632m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f47633n;

    public o1(h hVar, double d11, float f10, float f11) {
        super(null, null);
        this.k = hVar;
        double d12 = (3.141592653589793d * d11) / 180.0d;
        this.f47630j = d12;
        this.f47547e = hVar.f47547e;
        this.f47548f = hVar.f47548f;
        this.f47546d = hVar.f47546d;
        double dSin = Math.sin(d12);
        double dCos = Math.cos(d12);
        double d13 = f10;
        double d14 = 1.0d - dCos;
        double d15 = f11;
        float f12 = (float) ((d15 * dSin) + (d13 * d14));
        this.f47632m = f12;
        float f13 = (float) ((d15 * d14) - (d13 * dSin));
        this.f47633n = f13;
        float f14 = this.f47547e;
        double d16 = ((double) this.f47548f) * dSin;
        double d17 = ((double) this.f47546d) * dCos;
        float fMax = ((float) Math.max(((double) (-f14)) * dSin, Math.max(d16, Math.max(d16 + d17, d17 - (((double) f14) * dSin))))) + f12;
        float f15 = this.f47547e;
        double d18 = ((double) this.f47548f) * dSin;
        double d19 = ((double) this.f47546d) * dCos;
        float fMin = ((float) Math.min(((double) (-f15)) * dSin, Math.min(d18, Math.min(d18 + d19, d19 - (((double) f15) * dSin))))) + f12;
        this.f47631l = fMin;
        double d21 = ((double) this.f47547e) * dCos;
        float f16 = this.f47548f;
        double d22 = ((double) this.f47546d) * dSin;
        float fMax2 = (float) Math.max(d21, Math.max(((double) (-f16)) * dCos, Math.max(d22 - (((double) f16) * dCos), d22 + d21)));
        double d23 = ((double) this.f47547e) * dCos;
        float f17 = this.f47548f;
        double d24 = ((double) this.f47546d) * dSin;
        float fMin2 = (float) Math.min(d23, Math.min(((double) (-f17)) * dCos, Math.min(d24 - (((double) f17) * dCos), d24 + d23)));
        this.f47546d = fMax - fMin;
        this.f47547e = fMax2 + f13;
        this.f47548f = (-fMin2) - f13;
    }

    @Override // z60.h
    public final void c(w70.a aVar, float f10, float f11) {
        h hVar = this.k;
        hVar.getClass();
        float f12 = f11 - this.f47633n;
        float f13 = (this.f47632m - this.f47631l) + f10;
        double d11 = this.f47630j;
        float f14 = f13;
        float f15 = f12;
        aVar.f44090c.rotate((float) Math.toDegrees(-d11), f14, f15);
        hVar.c(aVar, f13, f12);
        aVar.f44090c.rotate((float) Math.toDegrees(d11), f14, f15);
    }

    @Override // z60.h
    public final int d() {
        return this.k.d();
    }
}
