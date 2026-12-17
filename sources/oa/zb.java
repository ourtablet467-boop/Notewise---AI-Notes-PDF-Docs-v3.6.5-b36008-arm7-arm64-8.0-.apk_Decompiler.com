package oa;

import java.math.RoundingMode;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class zb {
    public static long a(long j11, long j12) {
        long j13 = j11 + j12;
        boolean z5 = false;
        boolean z11 = (j11 ^ j12) < 0;
        if ((j11 ^ j13) >= 0) {
            z5 = true;
        }
        ac.a(z11 | z5, "checkedAdd", j11, j12);
        return j13;
    }

    public static long b(long j11, long j12) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j12) + Long.numberOfLeadingZeros(j12) + Long.numberOfLeadingZeros(~j11) + Long.numberOfLeadingZeros(j11);
        if (iNumberOfLeadingZeros > 65) {
            return j11 * j12;
        }
        ac.a(iNumberOfLeadingZeros >= 64, "checkedMultiply", j11, j12);
        ac.a((j11 >= 0) | (j12 != Long.MIN_VALUE), "checkedMultiply", j11, j12);
        long j13 = j11 * j12;
        ac.a(j11 == 0 || j13 / j11 == j12, "checkedMultiply", j11, j12);
        return j13;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static long c(long j11, long j12, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j13 = j11 / j12;
        long j14 = j11 - (j12 * j13);
        if (j14 == 0) {
            return j13;
        }
        boolean z5 = true;
        int i11 = ((int) ((j11 ^ j12) >> 63)) | 1;
        switch (xc.e.f45218a[roundingMode.ordinal()]) {
            case 1:
                if (j14 != 0) {
                    z5 = false;
                }
                ac.c(z5);
                return j13;
            case 2:
                return j13;
            case 3:
                if (i11 < 0) {
                    j13 += (long) i11;
                }
                return j13;
            case 4:
                j13 += (long) i11;
                return j13;
            case 5:
                if (i11 <= 0) {
                    return j13;
                }
                j13 += (long) i11;
                return j13;
            case 6:
            case 7:
            case 8:
                long jAbs = Math.abs(j14);
                long jAbs2 = jAbs - (Math.abs(j12) - jAbs);
                if (jAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP) {
                        if (roundingMode != RoundingMode.HALF_EVEN || (1 & j13) == 0) {
                            return j13;
                        }
                    }
                } else if (jAbs2 <= 0) {
                    return j13;
                }
                j13 += (long) i11;
                return j13;
            default:
                throw new AssertionError();
        }
    }

    public static long d(long j11, long j12) {
        ac.b(j11, "a");
        ac.b(j12, com.huawei.hms.feature.dynamic.e.b.f10563a);
        if (j11 == 0) {
            return j12;
        }
        if (j12 == 0) {
            return j11;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j11);
        long jNumberOfTrailingZeros = j11 >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j12);
        long j13 = j12 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j13) {
            long j14 = jNumberOfTrailingZeros - j13;
            long j15 = (j14 >> 63) & j14;
            long j16 = (j14 - j15) - j15;
            j13 += j15;
            jNumberOfTrailingZeros = j16 >> Long.numberOfTrailingZeros(j16);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    public static long e(long j11, long j12) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j12) + Long.numberOfLeadingZeros(j12) + Long.numberOfLeadingZeros(~j11) + Long.numberOfLeadingZeros(j11);
        if (iNumberOfLeadingZeros > 65) {
            return j11 * j12;
        }
        long j13 = ((j11 ^ j12) >>> 63) + LongCompanionObject.MAX_VALUE;
        boolean z5 = false;
        boolean z11 = iNumberOfLeadingZeros < 64;
        boolean z12 = j11 < 0;
        if (j12 == Long.MIN_VALUE) {
            z5 = true;
        }
        if (!(z11 | (z5 & z12))) {
            long j14 = j11 * j12;
            if (j11 == 0 || j14 / j11 == j12) {
                return j14;
            }
        }
        return j13;
    }
}
