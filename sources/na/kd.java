package na;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class kd {
    public static float a(float f10, float f11) {
        return f10 < f11 ? f11 : Math.min(f10, 1.0f);
    }

    public static int b(float f10) {
        return Math.round((360.0f - v(1, f10 % 360.0f)) % 360.0f) % 360;
    }

    public static double c(double d11) {
        return ((d11 % 6.283185307179586d) + 6.283185307179586d) % 6.283185307179586d;
    }

    public static PointF d(PointF pointF, RectF rectF) {
        return new PointF((rectF.width() * pointF.x) + rectF.left, (rectF.height() * pointF.y) + rectF.top);
    }

    public static double e(float f10, float f11, float f12, float f13) {
        float f14 = f10 - f12;
        float f15 = f11 - f13;
        return Math.sqrt((f15 * f15) + (f14 * f14));
    }

    public static double f(float f10, float f11, float f12, float f13, float f14, float f15) {
        if (f12 == f14 && f13 == f15) {
            return e(f10, f11, f12, f13);
        }
        float f16 = f14 - f12;
        float f17 = f15 - f13;
        return ((double) Math.abs(((f13 - f11) * f16) - ((f12 - f10) * f17))) / Math.sqrt((f17 * f17) + (f16 * f16));
    }

    public static double g(float f10, float f11, RectF rectF) {
        float f12 = rectF.left;
        if (f12 <= f10 && f10 <= rectF.right && rectF.top <= f11 && f11 <= rectF.bottom) {
            return 0.0d;
        }
        if (f12 <= f10 && f10 <= rectF.right) {
            return Math.min(Math.abs(f11 - rectF.top), Math.abs(f11 - rectF.bottom));
        }
        float f13 = rectF.top;
        if (f13 <= f11 && f11 <= rectF.bottom) {
            return Math.min(Math.abs(f10 - f12), Math.abs(f10 - rectF.right));
        }
        if (f10 < f12) {
            return f11 < f13 ? e(f10, f11, f12, f13) : e(f10, f11, f12, rectF.bottom);
        }
        return f11 < f13 ? e(f10, f11, rectF.right, f13) : e(f10, f11, rectF.right, rectF.bottom);
    }

    public static double h(PointF pointF, PointF pointF2) {
        return e(pointF.x, pointF.y, pointF2.x, pointF2.y);
    }

    public static float i(float f10, float f11, float f12, float f13, float f14, float f15) {
        float f16 = f10 - f12;
        float f17 = f11 - f13;
        float f18 = f14 - f12;
        float f19 = f15 - f13;
        float f21 = (f17 * f19) + (f16 * f18);
        float fAbs = Math.abs((f16 * f19) - (f17 * f18));
        if (fAbs <= 1.0E-12f) {
            return 0.0f;
        }
        return (((float) Math.hypot(f21, fAbs)) + f21) / fAbs;
    }

    public static PointF j(PointF pointF, PointF pointF2, PointF pointF3) {
        return new PointF((pointF3.x * 0.25f) + (pointF2.x * 0.5f) + (pointF.x * 0.25f), (pointF3.y * 0.25f) + (pointF2.y * 0.5f) + (pointF.y * 0.25f));
    }

    public static float[] k(float f10, float f11, float f12, float f13, float f14) {
        float[] fArr = {f12 - f10, f13 - f11};
        double d11 = f14;
        xd.h(fArr, d11);
        int iMax = Math.max(1, (int) Math.ceil(e(f10, f11, f12, f13) / d11));
        float[] fArr2 = new float[(iMax + 1) * 2];
        fArr2[0] = f10;
        fArr2[1] = f11;
        for (int i11 = 1; i11 < iMax; i11++) {
            int i12 = i11 * 2;
            fArr2[i12] = fArr2[i12 - 2] + fArr[0];
            fArr2[i12 + 1] = fArr2[i12 - 1] + fArr[1];
        }
        int i13 = iMax * 2;
        fArr2[i13] = f12;
        fArr2[i13 + 1] = f13;
        return fArr2;
    }

    public static float[] l(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[Math.min(fArr.length, fArr2.length) * 2];
        for (int i11 = 0; i11 < fArr.length; i11++) {
            int i12 = i11 * 2;
            fArr3[i12] = fArr[i11];
            fArr3[i12 + 1] = fArr2[i11];
        }
        return fArr3;
    }

    public static boolean m(double d11) {
        return (Double.isNaN(d11) || Double.isInfinite(d11)) ? false : true;
    }

    public static boolean n(float f10) {
        return (Float.isNaN(f10) || Float.isInfinite(f10)) ? false : true;
    }

    public static boolean o(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        for (int i11 = 0; i11 < 9; i11++) {
            if (!n(fArr[i11])) {
                return false;
            }
        }
        return true;
    }

    public static boolean p(RectF rectF) {
        return Float.isNaN(rectF.left) || Float.isNaN(rectF.top) || Float.isNaN(rectF.right) || Float.isNaN(rectF.bottom);
    }

    public static float q(float f10, float f11) {
        if (f10 <= 0.0f) {
            return 0.0f;
        }
        float f12 = f11 % f10;
        if (f12 < 0.0f) {
            f12 += f10;
        }
        return f12;
    }

    public static PointF r(float f10, float f11, RectF rectF, float f12, float f13) {
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        if (fWidth != 0.0f) {
            f12 = a((f10 - rectF.left) / fWidth, 0.0f);
        }
        if (fHeight != 0.0f) {
            f13 = a((f11 - rectF.top) / fHeight, 0.0f);
        }
        return new PointF(f12, f13);
    }

    public static int s(float f10, float f11, float f12, float f13, float f14, float f15) {
        double dSignum = Math.signum(xd.a(f12 - f10, f13 - f11, f14 - f10, f15 - f11));
        if (dSignum < 0.0d) {
            return -1;
        }
        return dSignum > 0.0d ? 1 : 0;
    }

    public static boolean t(float f10, float f11, float f12) {
        return Math.abs(f10 - f11) <= f12;
    }

    public static boolean u(PointF pointF, PointF pointF2) {
        return t(pointF.x, pointF2.x, 0.001f) && t(pointF.y, pointF2.y, 0.001f);
    }

    public static float v(int i11, float f10) {
        return new BigDecimal(Float.toString(f10)).setScale(i11, RoundingMode.HALF_UP).floatValue();
    }
}
