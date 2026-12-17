package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class t1 extends h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h f47708j;
    public final double k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final double f47709l;

    public t1(h hVar, double d11, double d12) {
        super(null, null);
        this.f47708j = hVar;
        d11 = (Double.isNaN(d11) || Double.isInfinite(d11)) ? 0.0d : d11;
        this.k = d11;
        d12 = (Double.isNaN(d12) || Double.isInfinite(d12)) ? 0.0d : d12;
        this.f47709l = d12;
        this.f47546d = hVar.f47546d * ((float) Math.abs(d11));
        this.f47547e = (d12 > 0.0d ? hVar.f47547e : -hVar.f47548f) * ((float) d12);
        this.f47548f = (d12 > 0.0d ? hVar.f47548f : -hVar.f47547e) * ((float) d12);
        this.f47549g = hVar.f47549g * ((float) d12);
    }

    @Override // z60.h
    public final void c(w70.a aVar, float f10, float f11) {
        double d11 = this.k;
        if (d11 != 0.0d) {
            double d12 = this.f47709l;
            if (d12 != 0.0d) {
                float f12 = d11 < 0.0d ? this.f47546d : 0.0f;
                aVar.i(f10 + f12, f11);
                aVar.e(d11, d12);
                this.f47708j.c(aVar, 0.0f, 0.0f);
                aVar.e(1.0d / d11, 1.0d / d12);
                aVar.i((-f10) - f12, -f11);
            }
        }
    }

    @Override // z60.h
    public final int d() {
        return this.f47708j.d();
    }
}
