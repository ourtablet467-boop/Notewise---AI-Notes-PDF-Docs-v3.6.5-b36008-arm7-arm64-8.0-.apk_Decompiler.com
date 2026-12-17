package cd;

import java.util.Arrays;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f4198a;

    public a(int i11, byte[] bArr) {
        byte[] bArr2 = new byte[i11];
        this.f4198a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i11);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return Arrays.equals(((a) obj).f4198a, this.f4198a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f4198a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Bytes(");
        byte[] bArr = this.f4198a;
        StringBuilder sb3 = new StringBuilder(bArr.length * 2);
        for (byte b11 : bArr) {
            int i11 = b11 & MessagePack.Code.EXT_TIMESTAMP;
            sb3.append("0123456789abcdef".charAt(i11 / 16));
            sb3.append("0123456789abcdef".charAt(i11 % 16));
        }
        sb2.append(sb3.toString());
        sb2.append(")");
        return sb2.toString();
    }
}
