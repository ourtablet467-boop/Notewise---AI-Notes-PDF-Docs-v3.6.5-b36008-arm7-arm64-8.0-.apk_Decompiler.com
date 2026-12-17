package l0;

import android.graphics.Color;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f26850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f26851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f26852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f26853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f26854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f26855f;

    public /* synthetic */ a(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f26850a = f10;
        this.f26851b = f11;
        this.f26852c = f12;
        this.f26853d = f13;
        this.f26854e = f14;
        this.f26855f = f15;
    }

    public static a a(int i11) {
        l lVar = l.k;
        float fE = b.e(Color.red(i11));
        float fE2 = b.e(Color.green(i11));
        float fE3 = b.e(Color.blue(i11));
        float[][] fArr = b.f26859d;
        float[] fArr2 = fArr[0];
        float f10 = (fArr2[2] * fE3) + (fArr2[1] * fE2) + (fArr2[0] * fE);
        float[] fArr3 = fArr[1];
        float f11 = (fArr3[2] * fE3) + (fArr3[1] * fE2) + (fArr3[0] * fE);
        float[] fArr4 = fArr[2];
        float f12 = (fE3 * fArr4[2]) + (fE2 * fArr4[1]) + (fE * fArr4[0]);
        float[][] fArr5 = b.f26856a;
        float[] fArr6 = fArr5[0];
        float f13 = (fArr6[2] * f12) + (fArr6[1] * f11) + (fArr6[0] * f10);
        float[] fArr7 = fArr5[1];
        float f14 = (fArr7[2] * f12) + (fArr7[1] * f11) + (fArr7[0] * f10);
        float[] fArr8 = fArr5[2];
        float f15 = (f12 * fArr8[2]) + (f11 * fArr8[1]) + (f10 * fArr8[0]);
        float[] fArr9 = lVar.f26890g;
        float f16 = lVar.f26892i;
        float f17 = lVar.f26887d;
        float f18 = lVar.f26884a;
        float f19 = fArr9[0] * f13;
        float f21 = fArr9[1] * f14;
        float f22 = fArr9[2] * f15;
        float f23 = lVar.f26891h;
        float fPow = (float) Math.pow(((double) (Math.abs(f19) * f23)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f21) * f23)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f22) * f23)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f19) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f21) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f22) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d11 = fSignum3;
        float f24 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d11)) / 11.0f;
        float f25 = ((float) (((double) (fSignum + fSignum2)) - (d11 * 2.0d))) / 9.0f;
        float f26 = fSignum2 * 20.0f;
        float f27 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f26)) / 20.0f;
        float f28 = (((fSignum * 40.0f) + f26) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f25, f24)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f29 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f28 * lVar.f26885b) / f18, lVar.f26893j * f17)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        float f31 = f18 + 4.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, lVar.f26889f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * lVar.f26888e) * lVar.f26886c) * ((float) Math.sqrt((f25 * f25) + (f24 * f24)))) / (f27 + 0.305f), 0.9d));
        float fSqrt = fPow5 * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        Math.sqrt((fPow5 * f17) / f31);
        float f32 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f16 * fSqrt * 0.0228f) + 1.0f)) * 43.85965f;
        double d12 = f29;
        return new a(fAtan2, fSqrt, fPow4, f32, fLog * ((float) Math.cos(d12)), fLog * ((float) Math.sin(d12)));
    }

    public static a b(float f10, float f11, float f12) {
        l lVar = l.k;
        float f13 = lVar.f26887d;
        double d11 = ((double) f10) / 100.0d;
        Math.sqrt(d11);
        float f14 = lVar.f26884a + 4.0f;
        float f15 = lVar.f26892i * f11;
        Math.sqrt(((f11 / ((float) Math.sqrt(d11))) * lVar.f26887d) / f14);
        float f16 = (1.7f * f10) / ((0.007f * f10) + 1.0f);
        float fLog = ((float) Math.log((((double) f15) * 0.0228d) + 1.0d)) * 43.85965f;
        double d12 = (3.1415927f * f12) / 180.0f;
        return new a(f12, f11, f10, f16, fLog * ((float) Math.cos(d12)), fLog * ((float) Math.sin(d12)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    public int c(l lVar) {
        float fSqrt;
        float f10 = this.f26851b;
        double d11 = f10;
        float f11 = this.f26852c;
        if (d11 != 0.0d) {
            double d12 = f11;
            if (d12 == 0.0d) {
                fSqrt = 0.0f;
            } else {
                fSqrt = f10 / ((float) Math.sqrt(d12 / 100.0d));
            }
        } else {
            fSqrt = 0.0f;
        }
        float f12 = lVar.f26889f;
        float f13 = lVar.f26891h;
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, f12), 0.73d), 1.1111111111111112d);
        double d13 = (this.f26850a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d13) + 3.8d)) * 0.25f;
        float fPow2 = lVar.f26884a * ((float) Math.pow(((double) f11) / 100.0d, (1.0d / ((double) lVar.f26887d)) / ((double) lVar.f26893j)));
        float f14 = fCos * 3846.1538f * lVar.f26888e * lVar.f26886c;
        float f15 = fPow2 / lVar.f26885b;
        float fSin = (float) Math.sin(d13);
        float fCos2 = (float) Math.cos(d13);
        float f16 = (((0.305f + f15) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f14 * 23.0f)));
        float f17 = fCos2 * f16;
        float f18 = f16 * fSin;
        float f19 = f15 * 460.0f;
        float f21 = ((288.0f * f18) + ((451.0f * f17) + f19)) / 1403.0f;
        float f22 = ((f19 - (891.0f * f17)) - (261.0f * f18)) / 1403.0f;
        float f23 = ((f19 - (f17 * 220.0f)) - (f18 * 6300.0f)) / 1403.0f;
        float f24 = 100.0f / f13;
        float fSignum = Math.signum(f21) * f24 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f21)) * 27.13d) / (400.0d - ((double) Math.abs(f21)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f22) * f24 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f22)) * 27.13d) / (400.0d - ((double) Math.abs(f22)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f23) * f24 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f23)) * 27.13d) / (400.0d - ((double) Math.abs(f23)))), 2.380952380952381d));
        float[] fArr = lVar.f26890g;
        float f25 = fSignum / fArr[0];
        float f26 = fSignum2 / fArr[1];
        float f27 = fSignum3 / fArr[2];
        float[][] fArr2 = b.f26857b;
        float[] fArr3 = fArr2[0];
        float f28 = (fArr3[2] * f27) + (fArr3[1] * f26) + (fArr3[0] * f25);
        float[] fArr4 = fArr2[1];
        float f29 = (fArr4[2] * f27) + (fArr4[1] * f26) + (fArr4[0] * f25);
        float[] fArr5 = fArr2[2];
        return m0.a.a(f28, f29, (f27 * fArr5[2]) + (f26 * fArr5[1]) + (f25 * fArr5[0]));
    }
}
