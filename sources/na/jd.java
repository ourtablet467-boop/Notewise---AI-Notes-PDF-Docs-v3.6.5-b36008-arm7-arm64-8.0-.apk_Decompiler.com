package na;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Size;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class jd {
    public static Matrix a(float[] fArr) {
        float fE = (float) kd.e(fArr[0], fArr[1], fArr[2], fArr[3]);
        float fE2 = (float) kd.e(fArr[0], fArr[1], fArr[6], fArr[7]);
        float f10 = (fArr[0] + fArr[2]) / 2.0f;
        float f11 = (fArr[1] + fArr[7]) / 2.0f;
        float f12 = fE / 2.0f;
        float f13 = f10 - f12;
        float f14 = fE2 / 2.0f;
        float f15 = f11 - f14;
        float f16 = f10 + f12;
        float f17 = f11 + f14;
        Matrix matrix = new Matrix();
        matrix.setPolyToPoly(fArr, 0, new float[]{f13, f15, f16, f15, f16, f17, f13, f17}, 0, 4);
        return matrix;
    }

    public static RectF b(float f10, float f11, float f12, float f13) {
        float f14 = f12 / 2.0f;
        float f15 = f13 / 2.0f;
        return new RectF(f10 - f14, f11 - f15, f10 + f14, f11 + f15);
    }

    public static oz.l c(ArrayList arrayList, double d11, double d12, oz.l lVar) {
        oz.k kVar;
        double dAbs;
        if (arrayList == null || arrayList.size() < 3 || !kd.m(d11) || !kd.m(d12)) {
            return oz.l.f33687d;
        }
        int i11 = 0;
        double d13 = 0.0d;
        double dAbs2 = 0.0d;
        while (i11 < arrayList.size() - 1) {
            PointF pointF = (PointF) arrayList.get(i11);
            i11++;
            PointF pointF2 = (PointF) arrayList.get(i11);
            float f10 = pointF.x;
            double d14 = ((double) f10) - d11;
            float f11 = pointF.y;
            double d15 = ((double) f11) - d12;
            double d16 = pointF2.x - f10;
            double d17 = pointF2.y - f11;
            double dHypot = Math.hypot(d16, d17);
            double dHypot2 = Math.hypot(d14, d15);
            if (dHypot >= 0.75d && dHypot2 >= 1.0E-6d) {
                double d18 = ((d14 * d17) - (d15 * d16)) / (dHypot2 * dHypot);
                d13 += d18;
                dAbs2 += Math.abs(d18);
            }
        }
        boolean zM = kd.m(d13);
        oz.k kVar2 = oz.k.f33685d;
        if (zM && kd.m(dAbs2) && dAbs2 >= 1.0E-6d) {
            kVar = d13 > 0.0d ? oz.k.f33683b : oz.k.f33684c;
            dAbs = Math.abs(d13) / dAbs2;
        } else {
            kVar = kVar2;
            dAbs = 0.0d;
        }
        if (lVar != null) {
            double d19 = lVar.f33689c;
            oz.k kVar3 = lVar.f33688b;
            if (kVar3 != kVar2) {
                if (kVar == kVar2) {
                    return lVar;
                }
                if (kVar == kVar3) {
                    return new oz.l(kVar, dAbs);
                }
                return dAbs > Math.max(0.4d, 0.2d + d19) ? new oz.l(kVar, dAbs) : new oz.l(kVar3, Math.max(0.1d, 1.0d - dAbs) * d19);
            }
        }
        return new oz.l(kVar, dAbs);
    }

    public static Size d(Size size, Size size2) {
        double width;
        double width2;
        if (size.getWidth() <= 0 || size.getHeight() <= 0 || size2.getWidth() <= 0 || size2.getHeight() <= 0) {
            return new Size(0, 0);
        }
        double height = ((double) size.getHeight()) / ((double) size.getWidth());
        if (height > ((double) size2.getHeight()) / ((double) size2.getWidth())) {
            width = ((double) size2.getHeight()) / height;
            width2 = size2.getHeight();
        } else {
            width = size2.getWidth();
            width2 = ((double) size2.getWidth()) * height;
        }
        return new Size((int) width, (int) width2);
    }

    public static Size e(Size size, Size size2) {
        return (size.getWidth() > size2.getWidth() || size.getHeight() > size2.getHeight()) ? d(size, size2) : size;
    }

    public static float[] f(RectF rectF, Matrix matrix) {
        float f10 = rectF.left;
        float f11 = rectF.top;
        float f12 = rectF.right;
        float f13 = rectF.bottom;
        float[] fArr = {f10, f11, f12, f11, f12, f13, f10, f13};
        matrix.mapPoints(fArr);
        return fArr;
    }

    public static Pair g(float[] fArr) {
        if (fArr.length < 2) {
            return new Pair(new PointF(), new PointF());
        }
        int i11 = 1;
        PointF pointF = new PointF(fArr[0], fArr[1]);
        double d11 = 0.0d;
        PointF pointF2 = pointF;
        while (i11 < fArr.length) {
            float f10 = fArr[i11 - 1];
            float f11 = fArr[i11];
            i11 += 2;
            for (int i12 = i11; i12 < fArr.length; i12 += 2) {
                float f12 = fArr[i12 - 1];
                float f13 = fArr[i12];
                double dE = kd.e(f10, f11, f12, f13);
                if (dE > d11) {
                    pointF = new PointF(f10, f11);
                    pointF2 = new PointF(f12, f13);
                    d11 = dE;
                }
            }
        }
        return new Pair(pointF, pointF2);
    }

    public static Pair h(float f10, float f11, float f12, float f13, float[] fArr) {
        if (fArr.length < 2) {
            return new Pair(new PointF(), new PointF());
        }
        PointF pointF = new PointF(fArr[0], fArr[1]);
        PointF pointF2 = new PointF(fArr[0], fArr[1]);
        double d11 = 0.0d;
        double d12 = 0.0d;
        for (int i11 = 1; i11 < fArr.length; i11 += 2) {
            int i12 = i11 - 1;
            double dF = kd.f(fArr[i12], fArr[i11], f10, f11, f12, f13);
            int iS = kd.s(f10, f11, f12, f13, fArr[i12], fArr[i11]);
            if (iS > 0) {
                if (dF > d11) {
                    pointF = new PointF(fArr[i12], fArr[i11]);
                    d11 = dF;
                }
            } else if (iS < 0 && dF > d12) {
                pointF2 = new PointF(fArr[i12], fArr[i11]);
                d12 = dF;
            }
        }
        return new Pair(pointF, pointF2);
    }

    public static float i(float f10, float f11, float f12, float f13) {
        if (f10 == f12) {
            return 0.0f;
        }
        return ((f13 * f10) - (f11 * f12)) / (f10 - f12);
    }

    public static float j(float f10, float f11, float f12, float f13) {
        if (f10 == f12) {
            return Float.POSITIVE_INFINITY;
        }
        return (f11 - f13) / (f10 - f12);
    }

    public static float[] k(float f10, float f11, float f12, float f13, float f14) {
        float fMax = Math.max(0.0f, Math.min(f14, 1.0f));
        return new float[]{k2.a.S(f12, f10, fMax, f10), k2.a.S(f13, f11, fMax, f11)};
    }

    public static float l(float f10, float f11, float f12, float f13, float f14, float f15) {
        float f16 = f12 - f10;
        float f17 = f13 - f11;
        float f18 = (f17 * f17) + (f16 * f16);
        if (f18 == 0.0f) {
            return 0.0f;
        }
        return Math.max(0.0f, Math.min((((f15 - f11) * f17) + ((f14 - f10) * f16)) / f18, 1.0f));
    }

    public static double m(float f10, float f11, float f12, float f13, float f14, float f15) {
        float f16 = f14 - f12;
        float f17 = f15 - f13;
        if (f16 == 0.0f && f17 == 0.0f) {
            return kd.e(f10, f11, f12, f13);
        }
        float fS = k2.a.S(f11, f13, f17, (f10 - f12) * f16) / ((f17 * f17) + (f16 * f16));
        if (fS >= 0.0f && fS <= 1.0f) {
            return kd.f(f10, f11, f12, f13, f14, f15);
        }
        return Double.POSITIVE_INFINITY;
    }

    public static void n(float f10, float f11, float f12, float f13, float[] fArr) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        if (f14 == 0.0f && f15 == 0.0f) {
            fArr[0] = f10;
            fArr[1] = f11;
            return;
        }
        float fS = k2.a.S(fArr[1], f11, f15, (fArr[0] - f10) * f14) / ((f15 * f15) + (f14 * f14));
        if (fS < 0.0f) {
            fArr[0] = f10;
            fArr[1] = f11;
        } else if (fS > 1.0f) {
            fArr[0] = f12;
            fArr[1] = f13;
        } else {
            fArr[0] = (f14 * fS) + f10;
            fArr[1] = (fS * f15) + f11;
        }
    }

    public static float[] o(float f10, float f11, float f12, float f13, float f14, float f15) {
        if (f10 == f13 && f11 == f14) {
            return new float[0];
        }
        float f16 = f13 - f10;
        float f17 = f14 - f11;
        float[] fArr = {f16, f17};
        double dF = xd.f(f16, f17);
        float f18 = f12 - f15;
        if (dF <= Math.abs(f18)) {
            return new float[0];
        }
        double dAcos = Math.acos(((double) f18) / dF);
        fArr[0] = f16;
        fArr[1] = f17;
        xd.n(fArr, (float) dAcos);
        double d11 = f12;
        xd.h(fArr, d11);
        float f19 = f10 + fArr[0];
        float f21 = f11 + fArr[1];
        double d12 = f15;
        xd.h(fArr, d12);
        float f22 = f13 + fArr[0];
        float f23 = f14 + fArr[1];
        fArr[0] = f16;
        fArr[1] = f17;
        xd.n(fArr, (float) (-dAcos));
        xd.h(fArr, d11);
        float f24 = f10 + fArr[0];
        float f25 = f11 + fArr[1];
        xd.h(fArr, d12);
        return new float[]{f19, f21, f22, f23, f24, f25, f13 + fArr[0], f14 + fArr[1]};
    }

    public static float[] p(float[] fArr) {
        double dE = kd.e(fArr[2], fArr[3], fArr[4], fArr[5]);
        double dE2 = kd.e(fArr[0], fArr[1], fArr[4], fArr[5]);
        double dE3 = kd.e(fArr[0], fArr[1], fArr[2], fArr[3]);
        double d11 = dE + dE2 + dE3;
        if (d11 <= 0.0d || Double.isNaN(d11) || Double.isInfinite(d11)) {
            return new float[]{fArr[0], fArr[1]};
        }
        return new float[]{(float) (((((double) fArr[4]) * dE3) + ((((double) fArr[2]) * dE2) + (((double) fArr[0]) * dE))) / d11), (float) (((((double) fArr[5]) * dE3) + ((((double) fArr[3]) * dE2) + (((double) fArr[1]) * dE))) / d11)};
    }

    public static boolean q(float f10, float f11, float f12, float[] fArr) {
        float[] fArr2 = fArr;
        int length = fArr2.length / 2;
        boolean z5 = false;
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 * 2;
            boolean z11 = z5;
            float f13 = fArr2[i12];
            float f14 = fArr2[i12 + 1];
            float f15 = fArr2[(i12 + 2) % fArr2.length];
            float f16 = fArr2[(i12 + 3) % fArr2.length];
            float f17 = f11 - f14;
            float f18 = f13 - f15;
            float f19 = f14 - f16;
            if (f10 < ((f17 * f18) / f19) + f13) {
                if ((f14 > f11) != (f16 > f11)) {
                    z11 = !z11;
                }
            }
            boolean z12 = z11;
            int i13 = length;
            double d11 = f12;
            if (kd.e(f10, f11, f13, f14) < d11 || (kd.f(f10, f11, f13, f14, f15, f16) < d11 && xd.l(f10 - f13, f17, f15 - f13, f16 - f14) < 1.5707963267948966d && xd.l(f10 - f15, f11 - f16, f18, f19) < 1.5707963267948966d)) {
                return true;
            }
            i11++;
            fArr2 = fArr;
            z5 = z12;
            length = i13;
        }
        return z5;
    }

    public static boolean r(uc.f1 f1Var) {
        if (f1Var.size() >= 2) {
            PointF pointF = (PointF) f1Var.get(0);
            PointF pointF2 = (PointF) f1Var.get(f1Var.size() - 1);
            float[] fArr = {pointF.x - pointF2.x, pointF.y - pointF2.y};
            if (!xd.e(fArr)) {
                float fJ = j(pointF.x, pointF.y, pointF2.x, pointF2.y);
                float fI = i(pointF.x, pointF.y, pointF2.x, pointF2.y);
                float fSignum = Math.signum(fArr[0]);
                float fSignum2 = Math.signum(fArr[1]);
                PointF pointF3 = (PointF) f1Var.get(0);
                int i11 = 1;
                while (i11 < f1Var.size()) {
                    PointF pointF4 = (PointF) f1Var.get(i11);
                    float[] fArr2 = {pointF3.x - pointF4.x, pointF3.y - pointF4.y};
                    if (!xd.e(fArr2)) {
                        float fJ2 = j(pointF3.x, pointF3.y, pointF4.x, pointF4.y);
                        float fI2 = i(pointF3.x, pointF3.y, pointF4.x, pointF4.y);
                        if (s(fJ, fJ2) && Math.abs(fI - fI2) <= 1.0f && fSignum == Math.signum(fArr2[0]) && fSignum2 == Math.signum(fArr2[1])) {
                            i11++;
                            pointF3 = pointF4;
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static boolean s(float f10, float f11) {
        double degrees = Math.toDegrees(Math.abs(u(f10) - u(f11)));
        if (degrees > 90.0d) {
            degrees = Math.abs(180.0d - degrees);
        }
        return degrees < 0.001d;
    }

    public static PointF t(float f10, float f11, float f12, float f13, oz.i iVar) {
        float f14 = iVar.f33677b;
        float f15 = iVar.f33678c;
        float f16 = iVar.f33679d;
        float f17 = iVar.f33680e;
        if (!Float.isFinite(f14) || !Float.isFinite(f15) || !Float.isFinite(f16) || !Float.isFinite(f17)) {
            return new PointF(f10, f11);
        }
        float f18 = f10 - f12;
        float f19 = f11 - f13;
        if (f18 == 0.0f && f19 == 0.0f) {
            return new PointF(f10, f11);
        }
        float f21 = (f14 * f17) - (f16 * f15);
        if (!Float.isFinite(f21) || Math.abs(f21) <= 1.0E-6f) {
            return new PointF(f10, f11);
        }
        float f22 = ((f17 * f18) - (f16 * f19)) / f21;
        float f23 = ((f14 * f19) + ((-f15) * f18)) / f21;
        if (!Float.isFinite(f22) || !Float.isFinite(f23)) {
            return new PointF(f10, f11);
        }
        float fSqrt = (float) Math.sqrt((f23 * f23) + (f22 * f22));
        return (!Float.isFinite(fSqrt) || fSqrt <= 1.0E-6f) ? new PointF(f10, f11) : new PointF((f18 / fSqrt) + f12, (f19 / fSqrt) + f13);
    }

    public static double u(float f10) {
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            return 1.5707963267948966d;
        }
        return Math.atan(f10);
    }

    public static void v(float f10, float f11, float[] fArr, float f12, int i11, float[] fArr2, int i12) {
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = (i13 * 2) + i12;
            fArr2[i14] = fArr[0] + f10;
            fArr2[i14 + 1] = fArr[1] + f11;
            xd.n(fArr, f12);
        }
    }

    public static void w(float f10, float f11, float f12, float f13, float f14, float f15, int i11, float[] fArr, int i12) {
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = (i13 * 2) + i12;
            double d11 = (i13 * f15) + f14;
            fArr[i14] = (((float) Math.cos(d11)) * f12) + f10;
            fArr[i14 + 1] = (((float) Math.sin(d11)) * f13) + f11;
        }
    }
}
