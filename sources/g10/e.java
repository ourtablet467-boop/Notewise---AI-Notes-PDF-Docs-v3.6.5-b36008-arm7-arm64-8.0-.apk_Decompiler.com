package g10;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f19841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f19842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean[] f19843c;

    static {
        char[] cArr = new char[512];
        for (int i11 = 0; i11 < 256; i11++) {
            cArr[i11] = "0123456789abcdef".charAt(i11 >>> 4);
            cArr[i11 | 256] = "0123456789abcdef".charAt(i11 & 15);
        }
        f19841a = cArr;
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i12 = 0; i12 < 16; i12++) {
            bArr["0123456789abcdef".charAt(i12)] = (byte) i12;
        }
        f19842b = bArr;
        boolean[] zArr = new boolean[65535];
        int i13 = 0;
        while (i13 < 65535) {
            zArr[i13] = (48 <= i13 && i13 <= 57) || (97 <= i13 && i13 <= 102);
            i13++;
        }
        f19843c = zArr;
    }

    public static void a(CharSequence charSequence, int i11, byte[] bArr) {
        byte[] bArr2;
        byte b11;
        byte b12;
        for (int i12 = 0; i12 < i11; i12 += 2) {
            int i13 = i12 / 2;
            char cCharAt = charSequence.charAt(i12);
            char cCharAt2 = charSequence.charAt(i12 + 1);
            if (cCharAt >= 128 || (b11 = (bArr2 = f19842b)[cCharAt]) == -1) {
                throw new IllegalArgumentException("invalid character " + cCharAt);
            }
            if (cCharAt2 >= 128 || (b12 = bArr2[cCharAt2]) == -1) {
                throw new IllegalArgumentException("invalid character " + cCharAt2);
            }
            bArr[i13] = (byte) (b12 | (b11 << 4));
        }
    }
}
