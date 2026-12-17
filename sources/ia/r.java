package ia;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f23265c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f23266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Character f23267b;

    static {
        new q("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new q("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new r("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new r("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        f23265c = new p(new o("base16()", "0123456789ABCDEF".toCharArray()));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public r(o oVar, Character ch2) {
        this.f23266a = oVar;
        if (ch2 != null) {
            byte[] bArr = oVar.f23262g;
            if (bArr.length > 61 && bArr[61] != -1) {
                throw new IllegalArgumentException(a.c("Padding character %s was already in alphabet", ch2));
            }
        }
        this.f23267b = ch2;
    }

    public void a(StringBuilder sb2, byte[] bArr, int i11) {
        int i12 = 0;
        a.e(0, i11, bArr.length);
        while (i12 < i11) {
            o oVar = this.f23266a;
            b(sb2, bArr, i12, Math.min(oVar.f23261f, i11 - i12));
            i12 += oVar.f23261f;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void b(StringBuilder sb2, byte[] bArr, int i11, int i12) {
        a.e(i11, i11 + i12, bArr.length);
        o oVar = this.f23266a;
        int i13 = oVar.f23261f;
        int i14 = oVar.f23259d;
        if (i12 > i13) {
            throw new IllegalArgumentException();
        }
        int i15 = 0;
        long j11 = 0;
        for (int i16 = 0; i16 < i12; i16++) {
            j11 = (j11 | ((long) (bArr[i11 + i16] & MessagePack.Code.EXT_TIMESTAMP))) << 8;
        }
        int i17 = (i12 + 1) * 8;
        while (i15 < i12 * 8) {
            sb2.append(oVar.f23257b[((int) (j11 >>> ((i17 - i14) - i15))) & oVar.f23258c]);
            i15 += i14;
        }
        if (this.f23267b != null) {
            while (i15 < oVar.f23261f * 8) {
                sb2.append('=');
                i15 += i14;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String c(int i11, byte[] bArr) {
        a.e(0, i11, bArr.length);
        o oVar = this.f23266a;
        int i12 = oVar.f23261f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb2 = new StringBuilder(oVar.f23260e * a.a(i11, i12));
        try {
            a(sb2, bArr, i11);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f23266a.equals(rVar.f23266a) && Objects.equals(this.f23267b, rVar.f23267b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f23266a.hashCode() ^ Objects.hashCode(this.f23267b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        o oVar = this.f23266a;
        sb2.append(oVar);
        if (8 % oVar.f23259d != 0) {
            Character ch2 = this.f23267b;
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

    public r(String str, String str2) {
        this(new o(str, str2.toCharArray()), (Character) '=');
    }
}
