package wc;

import com.google.common.io.BaseEncoding$DecodingException;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final char[] f44179g;

    public b(a aVar) {
        super(aVar, (Character) null);
        this.f44179g = new char[512];
        char[] cArr = aVar.f44171b;
        tc.b.e(cArr.length == 16);
        for (int i11 = 0; i11 < 256; i11++) {
            char[] cArr2 = this.f44179g;
            cArr2[i11] = cArr[i11 >>> 4];
            cArr2[i11 | 256] = cArr[i11 & 15];
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // wc.d
    public final int b(byte[] bArr, CharSequence charSequence) throws BaseEncoding$DecodingException {
        if (charSequence.length() % 2 == 1) {
            throw new BaseEncoding$DecodingException("Invalid input length " + charSequence.length());
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i11);
            a aVar = this.f44183a;
            bArr[i12] = (byte) ((aVar.a(cCharAt) << 4) | aVar.a(charSequence.charAt(i11 + 1)));
            i11 += 2;
            i12++;
        }
        return i12;
    }

    @Override // wc.d
    public final void e(StringBuilder sb2, byte[] bArr, int i11) {
        tc.b.m(0, i11, bArr.length);
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = bArr[i12] & MessagePack.Code.EXT_TIMESTAMP;
            char[] cArr = this.f44179g;
            sb2.append(cArr[i13]);
            sb2.append(cArr[i13 | 256]);
        }
    }
}
