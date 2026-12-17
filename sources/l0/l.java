package l0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final l k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f26884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f26885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f26886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f26887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f26888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f26889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f26890g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f26891h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f26892i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f26893j;

    static {
        float[] fArr = b.f26858c;
        float fL = (float) ((((double) b.l()) * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = b.f26856a;
        float f10 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f11 = fArr3[0] * f10;
        float f12 = fArr[1];
        float f13 = (fArr3[1] * f12) + f11;
        float f14 = fArr[2];
        float f15 = (fArr3[2] * f14) + f13;
        float[] fArr4 = fArr2[1];
        float f16 = (fArr4[2] * f14) + (fArr4[1] * f12) + (fArr4[0] * f10);
        float[] fArr5 = fArr2[2];
        float f17 = (f14 * fArr5[2]) + (f12 * fArr5[1]) + (f10 * fArr5[0]);
        float f18 = ((double) 1.0f) >= 0.9d ? 0.69f : 0.655f;
        float fExp = (1.0f - (((float) Math.exp(((-fL) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d11 = fExp;
        if (d11 > 1.0d) {
            fExp = 1.0f;
        } else if (d11 < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f15) * fExp) + 1.0f) - fExp, (((100.0f / f16) * fExp) + 1.0f) - fExp, (((100.0f / f17) * fExp) + 1.0f) - fExp};
        float f19 = 1.0f / ((5.0f * fL) + 1.0f);
        float f21 = f19 * f19 * f19 * f19;
        float f22 = 1.0f - f21;
        float fCbrt = (0.1f * f22 * f22 * ((float) Math.cbrt(((double) fL) * 5.0d))) + (f21 * fL);
        float fL2 = b.l() / fArr[1];
        double d12 = fL2;
        float fSqrt = ((float) Math.sqrt(d12)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d12, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f15)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f16)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f17)) / 100.0d, 0.42d)};
        float f23 = fArr7[0];
        float f24 = (f23 * 400.0f) / (f23 + 27.13f);
        float f25 = fArr7[1];
        float f26 = (f25 * 400.0f) / (f25 + 27.13f);
        float f27 = fArr7[2];
        float[] fArr8 = {f24, f26, (400.0f * f27) / (f27 + 27.13f)};
        k = new l(fL2, ((fArr8[2] * 0.05f) + (fArr8[0] * 2.0f) + fArr8[1]) * fPow, fPow, fPow, f18, 1.0f, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    public l(float f10, float f11, float f12, float f13, float f14, float f15, float[] fArr, float f16, float f17, float f18) {
        this.f26889f = f10;
        this.f26884a = f11;
        this.f26885b = f12;
        this.f26886c = f13;
        this.f26887d = f14;
        this.f26888e = f15;
        this.f26890g = fArr;
        this.f26891h = f16;
        this.f26892i = f17;
        this.f26893j = f18;
    }
}
