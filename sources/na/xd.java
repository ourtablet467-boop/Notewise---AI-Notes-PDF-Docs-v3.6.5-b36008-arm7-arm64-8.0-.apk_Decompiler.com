package na;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class xd {
    public static float a(float f10, float f11, float f12, float f13) {
        return (f10 * f13) - (f11 * f12);
    }

    public static float[][] b(float[] fArr, float[] fArr2, float[] fArr3) {
        double dA = a(fArr2[0], fArr2[1], fArr3[0], fArr3[1]);
        if (dA == 0.0d) {
            return null;
        }
        double dA2 = ((double) a(fArr[0], fArr[1], fArr3[0], fArr3[1])) / dA;
        double dA3 = ((double) a(fArr2[0], fArr2[1], fArr[0], fArr[1])) / dA;
        return new float[][]{new float[]{(float) (((double) fArr2[0]) * dA2), (float) (dA2 * ((double) fArr2[1]))}, new float[]{(float) (((double) fArr3[0]) * dA3), (float) (dA3 * ((double) fArr3[1]))}};
    }

    public static double c(float f10, float f11, float f12, float f13) {
        double degrees = Math.toDegrees(m(f10, f11, f12, f13));
        double d11 = Double.isNaN(degrees) ? 0.0d : degrees % 360.0d;
        if (d11 >= 360.0d) {
            return 0.0d;
        }
        return d11;
    }

    public static double d(float f10, float f11) {
        return c(1.0f, 0.0f, f10, f11);
    }

    public static boolean e(float[] fArr) {
        return fArr[0] == 0.0f && fArr[1] == 0.0f;
    }

    public static double f(float f10, float f11) {
        return Math.sqrt((f11 * f11) + (f10 * f10));
    }

    public static double g(float[] fArr) {
        return f(fArr[0], fArr[1]);
    }

    public static void h(float[] fArr, double d11) {
        double dG = g(fArr);
        if (dG == 0.0d) {
            return;
        }
        double d12 = d11 / dG;
        fArr[0] = (float) (((double) fArr[0]) * d12);
        fArr[1] = (float) (((double) fArr[1]) * d12);
    }

    public static void i(float[] fArr, double d11) {
        double dF = f(fArr[0], fArr[1]);
        if (dF != 0.0d) {
            if (dF <= d11) {
                return;
            }
            double d12 = d11 / dF;
            fArr[0] = (float) (((double) fArr[0]) * d12);
            fArr[1] = (float) (((double) fArr[1]) * d12);
        }
    }

    public static float[] j(float[] fArr, float[] fArr2) {
        if (e(fArr) || e(fArr2)) {
            return new float[2];
        }
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr2[0];
        float f13 = fArr2[1];
        double dF = ((double) ((f11 * f13) + (f10 * f12))) / f(f12, f13);
        float[] fArr3 = {fArr2[0], fArr2[1]};
        h(fArr3, dF);
        return fArr3;
    }

    public static float[] k(float[] fArr, float[] fArr2) {
        if (e(fArr) || e(fArr2)) {
            return new float[2];
        }
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr2[0];
        float f13 = fArr2[1];
        double dMax = Math.max(0.0d, ((double) ((f11 * f13) + (f10 * f12))) / ((double) ((f13 * f13) + (f12 * f12))));
        return new float[]{(float) (((double) fArr2[0]) * dMax), (float) (((double) fArr2[1]) * dMax)};
    }

    public static double l(float f10, float f11, float f12, float f13) {
        double dF = f(f10, f11);
        double dF2 = f(f12, f13);
        if (dF == 0.0d || dF2 == 0.0d) {
            return 0.0d;
        }
        return Math.acos(Math.min(1.0d, Math.max(-1.0d, ((double) ((f11 * f13) + (f10 * f12))) / (dF * dF2))));
    }

    public static double m(float f10, float f11, float f12, float f13) {
        double dF = f(f10, f11);
        double dF2 = f(f12, f13);
        if (dF == 0.0d || dF2 == 0.0d) {
            return 0.0d;
        }
        double d11 = dF * dF2;
        double dMin = Math.min(1.0d, Math.max(-1.0d, ((double) ((f11 * f13) + (f10 * f12))) / d11));
        double dAcos = ((double) ((f10 * f13) - (f11 * f12))) / d11 < 0.0d ? 6.283185307179586d - Math.acos(dMin) : Math.acos(dMin);
        if (Double.isNaN(dAcos)) {
            return 0.0d;
        }
        return dAcos;
    }

    public static void n(float[] fArr, double d11) {
        double dCos = Math.cos(d11);
        double dSin = Math.sin(d11);
        float f10 = fArr[0];
        float f11 = fArr[1];
        double d12 = (((double) f10) * dCos) - (((double) f11) * dSin);
        fArr[0] = (float) d12;
        fArr[1] = (float) ((dCos * ((double) f11)) + (dSin * ((double) f10)));
    }

    public static void o(float[] fArr, double d11) {
        fArr[0] = (float) (((double) fArr[0]) * d11);
        fArr[1] = (float) (((double) fArr[1]) * d11);
    }
}
