package oa;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class yb {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int a(int i11, int i12) {
        long j11 = ((long) i11) + ((long) i12);
        int i13 = (int) j11;
        if (j11 == ((long) i13)) {
            return i13;
        }
        throw new ArithmeticException("overflow: checkedAdd(" + i11 + ", " + i12 + ")");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public static int b(int i11, int i12) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i12 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i13 = i11 / i12;
        int i14 = i11 - (i12 * i13);
        if (i14 != 0) {
            boolean z5 = true;
            int i15 = ((i11 ^ i12) >> 31) | 1;
            switch (xc.d.f45217a[roundingMode.ordinal()]) {
                case 1:
                    if (i14 != 0) {
                        z5 = false;
                    }
                    ac.c(z5);
                    return i13;
                case 2:
                    break;
                case 3:
                    if (i15 < 0) {
                        i13 += i15;
                    }
                    break;
                case 4:
                    i13 += i15;
                    break;
                case 5:
                    if (i15 > 0) {
                        i13 += i15;
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    int iAbs = Math.abs(i14);
                    int iAbs2 = iAbs - (Math.abs(i12) - iAbs);
                    if (iAbs2 == 0) {
                        RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                        RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    } else if (iAbs2 > 0) {
                        i13 += i15;
                    }
                    break;
                default:
                    throw new AssertionError();
            }
        }
        return i13;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static int c(int i11) {
        RoundingMode roundingMode = RoundingMode.UNNECESSARY;
        if (i11 <= 0) {
            throw new IllegalArgumentException(a2.b.f(i11, "x (", ") must be > 0"));
        }
        boolean z5 = true;
        switch (xc.d.f45217a[roundingMode.ordinal()]) {
            case 1:
                boolean z11 = i11 > 0;
                if (((i11 - 1) & i11) != 0) {
                    z5 = false;
                }
                ac.c(z11 & z5);
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i11 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i11);
                return ((~(~(((-1257966797) >>> iNumberOfLeadingZeros) - i11))) >>> 31) + (31 - iNumberOfLeadingZeros);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i11);
    }
}
