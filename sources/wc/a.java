package wc;

import com.google.common.io.BaseEncoding$DecodingException;
import java.math.RoundingMode;
import java.util.Arrays;
import oa.yb;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f44171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f44172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f44173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f44174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f44175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f44176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f44177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f44178i;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a(String str, char[] cArr, byte[] bArr, boolean z5) {
        str.getClass();
        this.f44170a = str;
        cArr.getClass();
        this.f44171b = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            int iC = yb.c(length);
            this.f44173d = iC;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iC);
            int i11 = 1 << (3 - iNumberOfTrailingZeros);
            this.f44174e = i11;
            this.f44175f = iC >> iNumberOfTrailingZeros;
            this.f44172c = cArr.length - 1;
            this.f44176g = bArr;
            boolean[] zArr = new boolean[i11];
            for (int i12 = 0; i12 < this.f44175f; i12++) {
                int i13 = this.f44173d;
                RoundingMode roundingMode2 = RoundingMode.CEILING;
                zArr[yb.b(i12 * 8, i13)] = true;
            }
            this.f44177h = zArr;
            this.f44178i = z5;
        } catch (ArithmeticException e10) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e10);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public final int a(char c8) throws BaseEncoding$DecodingException {
        if (c8 > 127) {
            throw new BaseEncoding$DecodingException("Unrecognized character: 0x" + Integer.toHexString(c8));
        }
        byte b11 = this.f44176g[c8];
        if (b11 != -1) {
            return b11;
        }
        if (c8 <= ' ' || c8 == 127) {
            throw new BaseEncoding$DecodingException("Unrecognized character: 0x" + Integer.toHexString(c8));
        }
        throw new BaseEncoding$DecodingException("Unrecognized character: " + c8);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f44178i == aVar.f44178i && Arrays.equals(this.f44171b, aVar.f44171b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f44171b) + (this.f44178i ? 1231 : 1237);
    }

    public final String toString() {
        return this.f44170a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public a(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i11 = 0; i11 < cArr.length; i11++) {
            char c8 = cArr[i11];
            boolean z5 = true;
            if (!(c8 < 128)) {
                throw new IllegalArgumentException(tc.b.u("Non-ASCII character: %s", Character.valueOf(c8)));
            }
            if (bArr[c8] != -1) {
                z5 = false;
            }
            if (!z5) {
                throw new IllegalArgumentException(tc.b.u("Duplicate character: %s", Character.valueOf(c8)));
            }
            bArr[c8] = (byte) i11;
        }
        this(str, cArr, bArr, false);
    }
}
