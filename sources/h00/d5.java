package h00;

import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f21000a = Logger.getLogger(d5.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f21001b = "-bin".getBytes(tc.j.f40214a);

    public static boolean a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length - bArr2.length;
        if (length < 0) {
            return false;
        }
        for (int i11 = length; i11 < bArr.length; i11++) {
            if (bArr[i11] != bArr2[i11 - length]) {
                return false;
            }
        }
        return true;
    }
}
