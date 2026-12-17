package xc;

import java.math.RoundingMode;
import oa.ac;
import oa.xb;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f45216a = 0;

    static {
        Math.log(2.0d);
    }

    public static boolean a(double d11) {
        if (!xb.b(d11) || (d11 != 0.0d && 52 - Long.numberOfTrailingZeros(xb.a(d11)) > Math.getExponent(d11))) {
            return false;
        }
        return true;
    }

    public static boolean b(double d11) {
        if (d11 > 0.0d && xb.b(d11)) {
            long jA = xb.a(d11);
            if ((jA & (jA - 1)) == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static int c(double d11) {
        boolean zB;
        RoundingMode roundingMode = RoundingMode.CEILING;
        boolean z5 = false;
        tc.b.f(d11 > 0.0d && xb.b(d11), "x must be positive and finite");
        int exponent = Math.getExponent(d11);
        if (Math.getExponent(d11) < -1022) {
            return c(d11 * 4.503599627370496E15d) - 52;
        }
        switch (b.f45215a[roundingMode.ordinal()]) {
            case 1:
                ac.c(b(d11));
                if (z5) {
                    exponent++;
                }
                return exponent;
            case 2:
                if (z5) {
                    exponent++;
                }
                return exponent;
            case 3:
                z5 = !b(d11);
                if (z5) {
                    exponent++;
                }
                return exponent;
            case 4:
                if (exponent < 0) {
                    z5 = true;
                }
                zB = b(d11);
                z5 &= !zB;
                if (z5) {
                    exponent++;
                }
                return exponent;
            case 5:
                if (exponent >= 0) {
                    z5 = true;
                }
                zB = b(d11);
                z5 &= !zB;
                if (z5) {
                    exponent++;
                }
                return exponent;
            case 6:
            case 7:
            case 8:
                double dLongBitsToDouble = Double.longBitsToDouble((Double.doubleToRawLongBits(d11) & 4503599627370495L) | 4607182418800017408L);
                if (dLongBitsToDouble * dLongBitsToDouble > 2.0d) {
                    z5 = true;
                }
                if (z5) {
                    exponent++;
                }
                return exponent;
            default:
                throw new AssertionError();
        }
    }
}
