package wc;

import com.google.common.io.BaseEncoding$DecodingException;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;
import oa.yb;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f44180d = new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f44181e = new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f44182f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f44183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Character f44184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile d f44185c;

    static {
        new d("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new d("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        f44182f = new b(new a("base16()", "0123456789ABCDEF".toCharArray()));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    public d(a aVar, Character ch2) {
        boolean z5;
        aVar.getClass();
        this.f44183a = aVar;
        if (ch2 != null) {
            char cCharValue = ch2.charValue();
            byte[] bArr = aVar.f44176g;
            if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            z5 = true;
        }
        tc.b.d(ch2, "Padding character %s was already in alphabet", z5);
        this.f44184b = ch2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final byte[] a(String str) {
        try {
            CharSequence charSequenceF = f(str);
            int length = (int) (((((long) this.f44183a.f44173d) * ((long) charSequenceF.length())) + 7) / 8);
            byte[] bArr = new byte[length];
            int iB = b(bArr, charSequenceF);
            if (iB == length) {
                return bArr;
            }
            byte[] bArr2 = new byte[iB];
            System.arraycopy(bArr, 0, bArr2, 0, iB);
            return bArr2;
        } catch (BaseEncoding$DecodingException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public int b(byte[] bArr, CharSequence charSequence) throws BaseEncoding$DecodingException {
        CharSequence charSequenceF = f(charSequence);
        int length = charSequenceF.length();
        a aVar = this.f44183a;
        boolean[] zArr = aVar.f44177h;
        int i11 = aVar.f44173d;
        int i12 = aVar.f44174e;
        if (!zArr[length % i12]) {
            throw new BaseEncoding$DecodingException("Invalid input length " + charSequenceF.length());
        }
        int i13 = 0;
        for (int i14 = 0; i14 < charSequenceF.length(); i14 += i12) {
            long jA = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < i12; i16++) {
                jA <<= i11;
                if (i14 + i16 < charSequenceF.length()) {
                    jA |= (long) aVar.a(charSequenceF.charAt(i15 + i14));
                    i15++;
                }
            }
            int i17 = aVar.f44175f;
            int i18 = (i17 * 8) - (i15 * i11);
            int i19 = (i17 - 1) * 8;
            while (i19 >= i18) {
                bArr[i13] = (byte) ((jA >>> i19) & 255);
                i19 -= 8;
                i13++;
            }
        }
        return i13;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String c(byte[] bArr) {
        int length = bArr.length;
        tc.b.m(0, length, bArr.length);
        a aVar = this.f44183a;
        int i11 = aVar.f44174e;
        int i12 = aVar.f44175f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb2 = new StringBuilder(yb.b(length, i12) * i11);
        try {
            e(sb2, bArr, length);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public final void d(StringBuilder sb2, byte[] bArr, int i11, int i12) {
        tc.b.m(i11, i11 + i12, bArr.length);
        a aVar = this.f44183a;
        int i13 = aVar.f44175f;
        int i14 = aVar.f44173d;
        int i15 = 0;
        tc.b.e(i12 <= i13);
        long j11 = 0;
        for (int i16 = 0; i16 < i12; i16++) {
            j11 = (j11 | ((long) (bArr[i11 + i16] & MessagePack.Code.EXT_TIMESTAMP))) << 8;
        }
        int i17 = ((i12 + 1) * 8) - i14;
        while (i15 < i12 * 8) {
            sb2.append(aVar.f44171b[((int) (j11 >>> (i17 - i15))) & aVar.f44172c]);
            i15 += i14;
        }
        Character ch2 = this.f44184b;
        if (ch2 != null) {
            while (i15 < aVar.f44175f * 8) {
                sb2.append(ch2.charValue());
                i15 += i14;
            }
        }
    }

    public void e(StringBuilder sb2, byte[] bArr, int i11) {
        int i12 = 0;
        tc.b.m(0, i11, bArr.length);
        while (i12 < i11) {
            a aVar = this.f44183a;
            d(sb2, bArr, i12, Math.min(aVar.f44175f, i11 - i12));
            i12 += aVar.f44175f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f44183a.equals(dVar.f44183a) && Objects.equals(this.f44184b, dVar.f44184b)) {
                return true;
            }
        }
        return false;
    }

    public final CharSequence f(CharSequence charSequence) {
        Character ch2 = this.f44184b;
        if (ch2 == null) {
            return charSequence;
        }
        char cCharValue = ch2.charValue();
        int length = charSequence.length() - 1;
        while (length >= 0 && charSequence.charAt(length) == cCharValue) {
            length--;
        }
        return charSequence.subSequence(0, length + 1);
    }

    public final int hashCode() {
        return this.f44183a.hashCode() ^ Objects.hashCode(this.f44184b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        a aVar = this.f44183a;
        sb2.append(aVar);
        if (8 % aVar.f44173d != 0) {
            Character ch2 = this.f44184b;
            if (ch2 == null) {
                sb2.append(".omitPadding()");
            } else {
                sb2.append(".withPadChar('");
                sb2.append(ch2);
                sb2.append("')");
            }
        }
        return sb2.toString();
    }

    public d(String str, String str2) {
        this(new a(str, str2.toCharArray()), (Character) '=');
    }
}
