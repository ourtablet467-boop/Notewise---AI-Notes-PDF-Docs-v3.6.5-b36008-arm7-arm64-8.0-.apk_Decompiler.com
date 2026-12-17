package vc;

import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f43090b = "0123456789abcdef".toCharArray();

    public final boolean equals(Object obj) {
        boolean z5;
        if (obj instanceof b) {
            byte[] bArr = ((a) this).f43089c;
            int length = bArr.length * 8;
            byte[] bArr2 = ((a) ((b) obj)).f43089c;
            if (length == bArr2.length * 8) {
                if (bArr.length != bArr2.length) {
                    z5 = false;
                } else {
                    z5 = true;
                    for (int i11 = 0; i11 < bArr.length; i11++) {
                        z5 &= bArr[i11] == bArr2[i11];
                    }
                }
                if (z5) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        byte[] bArr = ((a) this).f43089c;
        if (bArr.length * 8 >= 32) {
            tc.b.n(bArr.length, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", bArr.length >= 4);
            return ((bArr[3] & MessagePack.Code.EXT_TIMESTAMP) << 24) | (bArr[0] & MessagePack.Code.EXT_TIMESTAMP) | ((bArr[1] & MessagePack.Code.EXT_TIMESTAMP) << 8) | ((bArr[2] & MessagePack.Code.EXT_TIMESTAMP) << 16);
        }
        int i11 = bArr[0] & MessagePack.Code.EXT_TIMESTAMP;
        for (int i12 = 1; i12 < bArr.length; i12++) {
            i11 |= (bArr[i12] & MessagePack.Code.EXT_TIMESTAMP) << (i12 * 8);
        }
        return i11;
    }

    public final String toString() {
        byte[] bArr = ((a) this).f43089c;
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b11 : bArr) {
            char[] cArr = f43090b;
            sb2.append(cArr[(b11 >> 4) & 15]);
            sb2.append(cArr[b11 & 15]);
        }
        return sb2.toString();
    }
}
