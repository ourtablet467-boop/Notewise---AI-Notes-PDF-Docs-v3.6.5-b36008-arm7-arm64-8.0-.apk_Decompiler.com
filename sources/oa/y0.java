package oa;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class y0 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static int a(int i11, int i12) {
        RoundingMode roundingMode = RoundingMode.UP;
        if (i12 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i13 = i11 / i12;
        int i14 = i11 - (i12 * i13);
        if (i14 != 0) {
            int i15 = ((i11 ^ i12) >> 31) | 1;
            switch (ue.d.f41377a[roundingMode.ordinal()]) {
                case 1:
                case 2:
                    break;
                case 3:
                    i13 += i15;
                    break;
                case 4:
                    if (i15 > 0) {
                        i13 += i15;
                    }
                    break;
                case 5:
                    if (i15 < 0) {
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
}
