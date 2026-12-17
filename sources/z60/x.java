package z60;

import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class x extends h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f47734j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f47735l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f47736m;

    @Override // z60.h
    public final void c(w70.a aVar, float f10, float f11) {
        double d11;
        float f12 = this.f47735l;
        float f13 = this.f47736m;
        y70.a aVarD = aVar.d();
        Paint paint = aVar.f44089b;
        kb.f fVarC = aVar.c();
        double d12 = aVarD.f46005e;
        double d13 = aVarD.f46006f;
        if (d12 == d13) {
            y70.a aVarClone = aVarD.clone();
            double d14 = 1.0d / d12;
            double d15 = 1.0d / d13;
            aVarClone.f46005e = d14;
            aVarClone.f46006f = d15;
            aVarClone.f46003c.scale((float) d14, (float) d15);
            aVar.h(aVarClone);
            d11 = d12;
        } else {
            d11 = 1.0d;
        }
        aVar.g(new kb.f((float) (((double) f13) * d11)));
        float f14 = 2.0f;
        float f15 = f13 / 2.0f;
        double d16 = ((double) (f10 + f12)) * d11;
        float f16 = (float) ((((double) (f12 / 2.0f)) * d11) + d16);
        int iRound = (int) Math.round(((double) (f13 + f12)) * d11);
        int i11 = 0;
        while (i11 < this.f47734j) {
            float f17 = f14;
            double d17 = ((double) (f11 - this.f47547e)) * d11;
            paint.setStyle(Paint.Style.STROKE);
            float f18 = (float) ((((double) f15) * d11) + ((double) f16));
            aVar.f44090c.drawLine(f18, (float) d17, f18, (float) (((double) f11) * d11), paint);
            f16 += iRound;
            i11++;
            d16 = d16;
            f14 = f17;
            f15 = f15;
        }
        float f19 = f16;
        float f21 = f14;
        double d18 = d16;
        if (this.k) {
            double d19 = ((double) (f11 - (this.f47547e / f21))) * d11;
            paint.setStyle(Paint.Style.STROKE);
            float f22 = (float) d19;
            aVar.f44090c.drawLine((float) d18, f22, (float) (((double) f19) - ((d11 * ((double) f12)) / 2.0d)), f22, paint);
        }
        aVar.h(aVarD);
        aVar.g(fVarC);
    }

    @Override // z60.h
    public final int d() {
        return -1;
    }
}
