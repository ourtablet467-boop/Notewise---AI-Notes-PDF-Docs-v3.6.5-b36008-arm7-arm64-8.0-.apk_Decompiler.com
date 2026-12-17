package ia;

import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q extends r {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public q(String str, String str2) {
        char[] charArray = str2.toCharArray();
        super(new o(str, charArray), (Character) '=');
        if (charArray.length != 64) {
            throw new IllegalArgumentException();
        }
    }

    @Override // ia.r
    public final void a(StringBuilder sb2, byte[] bArr, int i11) {
        int i12 = 0;
        a.e(0, i11, bArr.length);
        for (int i13 = i11; i13 >= 3; i13 -= 3) {
            int i14 = ((bArr[i12 + 1] & MessagePack.Code.EXT_TIMESTAMP) << 8) | ((bArr[i12] & MessagePack.Code.EXT_TIMESTAMP) << 16) | (bArr[i12 + 2] & MessagePack.Code.EXT_TIMESTAMP);
            o oVar = this.f23266a;
            char[] cArr = oVar.f23257b;
            char[] cArr2 = oVar.f23257b;
            sb2.append(cArr[i14 >>> 18]);
            sb2.append(cArr2[(i14 >>> 12) & 63]);
            sb2.append(cArr2[(i14 >>> 6) & 63]);
            sb2.append(cArr2[i14 & 63]);
            i12 += 3;
        }
        if (i12 < i11) {
            b(sb2, bArr, i12, i11 - i12);
        }
    }
}
