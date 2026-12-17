package ia;

import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f23257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f23259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f23262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f23263h;

    /* JADX WARN: Code duplicated, block: B:40:0x0102 A[LOOP:1: B:38:0x00fd->B:40:0x0102, LOOP_END] */
    /* JADX WARN: Unreachable blocks removed: 5, instructions: 6 */
    public o(String str, char[] cArr) {
        int iNumberOfLeadingZeros;
        boolean[] zArr;
        int i11;
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i12 = 0; i12 < cArr.length; i12++) {
            char c8 = cArr[i12];
            boolean z5 = true;
            if (!(c8 < 128)) {
                throw new IllegalArgumentException(a.c("Non-ASCII character: %s", Character.valueOf(c8)));
            }
            if (bArr[c8] != -1) {
                z5 = false;
            }
            if (!z5) {
                throw new IllegalArgumentException(a.c("Duplicate character: %s", Character.valueOf(c8)));
            }
            bArr[c8] = (byte) i12;
        }
        this.f23256a = str;
        cArr.getClass();
        this.f23257b = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            if (length <= 0) {
                throw new IllegalArgumentException("x (0) must be > 0");
            }
            switch (s.f23268a[roundingMode.ordinal()]) {
                case 1:
                    if (((length - 1) & length) != 0) {
                        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                    }
                    break;
                case 2:
                case 3:
                    iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(length);
                    this.f23259d = iNumberOfLeadingZeros;
                    int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                    int i13 = 1 << (3 - iNumberOfTrailingZeros);
                    this.f23260e = i13;
                    this.f23261f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros;
                    this.f23258c = length - 1;
                    this.f23262g = bArr;
                    zArr = new boolean[i13];
                    for (i11 = 0; i11 < this.f23261f; i11++) {
                        int i14 = this.f23259d;
                        RoundingMode roundingMode2 = RoundingMode.CEILING;
                        zArr[a.a(i11 * 8, i14)] = true;
                    }
                    this.f23263h = false;
                    return;
                case 4:
                case 5:
                    iNumberOfLeadingZeros = 32 - Integer.numberOfLeadingZeros(length - 1);
                    this.f23259d = iNumberOfLeadingZeros;
                    int iNumberOfTrailingZeros2 = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                    int i15 = 1 << (3 - iNumberOfTrailingZeros2);
                    this.f23260e = i15;
                    this.f23261f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros2;
                    this.f23258c = length - 1;
                    this.f23262g = bArr;
                    zArr = new boolean[i15];
                    while (i11 < this.f23261f) {
                        int i16 = this.f23259d;
                        RoundingMode roundingMode3 = RoundingMode.CEILING;
                        zArr[a.a(i11 * 8, i16)] = true;
                    }
                    this.f23263h = false;
                    return;
                case 6:
                case 7:
                case 8:
                    int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(length);
                    iNumberOfLeadingZeros = (31 - iNumberOfLeadingZeros2) + ((((-1257966797) >>> iNumberOfLeadingZeros2) - length) >>> 31);
                    this.f23259d = iNumberOfLeadingZeros;
                    int iNumberOfTrailingZeros3 = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                    int i17 = 1 << (3 - iNumberOfTrailingZeros3);
                    this.f23260e = i17;
                    this.f23261f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros3;
                    this.f23258c = length - 1;
                    this.f23262g = bArr;
                    zArr = new boolean[i17];
                    while (i11 < this.f23261f) {
                        int i18 = this.f23259d;
                        RoundingMode roundingMode4 = RoundingMode.CEILING;
                        zArr[a.a(i11 * 8, i18)] = true;
                    }
                    this.f23263h = false;
                    return;
                default:
                    throw new AssertionError();
            }
        } catch (ArithmeticException e10) {
            throw new IllegalArgumentException(n2.q.g(cArr.length, "Illegal alphabet length "), e10);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f23263h == oVar.f23263h && Arrays.equals(this.f23257b, oVar.f23257b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f23257b) + (true != this.f23263h ? 1237 : 1231);
    }

    public final String toString() {
        return this.f23256a;
    }
}
