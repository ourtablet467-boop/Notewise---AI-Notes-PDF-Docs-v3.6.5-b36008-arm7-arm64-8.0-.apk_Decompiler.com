package ia;

import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final char[] f23264d;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public p(o oVar) {
        super(oVar, (Character) null);
        this.f23264d = new char[512];
        char[] cArr = oVar.f23257b;
        if (cArr.length != 16) {
            throw new IllegalArgumentException();
        }
        for (int i11 = 0; i11 < 256; i11++) {
            char[] cArr2 = this.f23264d;
            cArr2[i11] = cArr[i11 >>> 4];
            cArr2[i11 | 256] = cArr[i11 & 15];
        }
    }

    @Override // ia.r
    public final void a(StringBuilder sb2, byte[] bArr, int i11) {
        a.e(0, i11, bArr.length);
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = bArr[i12] & MessagePack.Code.EXT_TIMESTAMP;
            char[] cArr = this.f23264d;
            sb2.append(cArr[i13]);
            sb2.append(cArr[i13 | 256]);
        }
    }
}
