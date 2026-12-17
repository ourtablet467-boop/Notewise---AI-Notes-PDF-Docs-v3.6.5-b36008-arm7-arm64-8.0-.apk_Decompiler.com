package wc;

import com.google.common.io.BaseEncoding$DecodingException;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends d {
    public c(String str, String str2) {
        this(new a(str, str2.toCharArray()), (Character) '=');
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // wc.d
    public final int b(byte[] bArr, CharSequence charSequence) throws BaseEncoding$DecodingException {
        CharSequence charSequenceF = f(charSequence);
        int length = charSequenceF.length();
        a aVar = this.f44183a;
        if (!aVar.f44177h[length % aVar.f44174e]) {
            throw new BaseEncoding$DecodingException("Invalid input length " + charSequenceF.length());
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < charSequenceF.length()) {
            int i13 = i11 + 2;
            int iA = (aVar.a(charSequenceF.charAt(i11 + 1)) << 12) | (aVar.a(charSequenceF.charAt(i11)) << 18);
            int i14 = i12 + 1;
            bArr[i12] = (byte) (iA >>> 16);
            if (i13 < charSequenceF.length()) {
                int i15 = i11 + 3;
                int iA2 = iA | (aVar.a(charSequenceF.charAt(i13)) << 6);
                int i16 = i12 + 2;
                bArr[i14] = (byte) ((iA2 >>> 8) & 255);
                if (i15 < charSequenceF.length()) {
                    i11 += 4;
                    i12 += 3;
                    bArr[i16] = (byte) ((iA2 | aVar.a(charSequenceF.charAt(i15))) & 255);
                } else {
                    i12 = i16;
                    i11 = i15;
                }
            } else {
                i12 = i14;
                i11 = i13;
            }
        }
        return i12;
    }

    @Override // wc.d
    public final void e(StringBuilder sb2, byte[] bArr, int i11) {
        int i12 = 0;
        tc.b.m(0, i11, bArr.length);
        for (int i13 = i11; i13 >= 3; i13 -= 3) {
            int i14 = i12 + 2;
            int i15 = ((bArr[i12 + 1] & MessagePack.Code.EXT_TIMESTAMP) << 8) | ((bArr[i12] & MessagePack.Code.EXT_TIMESTAMP) << 16);
            i12 += 3;
            int i16 = i15 | (bArr[i14] & MessagePack.Code.EXT_TIMESTAMP);
            a aVar = this.f44183a;
            char[] cArr = aVar.f44171b;
            char[] cArr2 = aVar.f44171b;
            sb2.append(cArr[i16 >>> 18]);
            sb2.append(cArr2[(i16 >>> 12) & 63]);
            sb2.append(cArr2[(i16 >>> 6) & 63]);
            sb2.append(cArr2[i16 & 63]);
        }
        if (i12 < i11) {
            d(sb2, bArr, i12, i11 - i12);
        }
    }

    public c(a aVar, Character ch2) {
        super(aVar, ch2);
        tc.b.e(aVar.f44171b.length == 64);
    }
}
