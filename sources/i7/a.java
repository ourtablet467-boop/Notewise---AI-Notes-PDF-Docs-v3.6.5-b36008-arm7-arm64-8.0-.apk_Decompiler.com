package i7;

import java.security.SecureRandom;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SecureRandom f23160a = new SecureRandom();

    static {
        "_-0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    }

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    public static String a(SecureRandom secureRandom, char[] cArr, int i11) {
        if (secureRandom == null) {
            throw new IllegalArgumentException("random cannot be null.");
        }
        if (cArr == null) {
            throw new IllegalArgumentException("alphabet cannot be null.");
        }
        if (cArr.length == 0 || cArr.length >= 256) {
            throw new IllegalArgumentException("alphabet must contain between 1 and 255 symbols.");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("size must be greater than zero.");
        }
        int iFloor = (2 << ((int) Math.floor(Math.log(cArr.length - 1) / Math.log(2.0d)))) - 1;
        int iCeil = (int) Math.ceil(((((double) iFloor) * 1.6d) * ((double) i11)) / ((double) cArr.length));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            byte[] bArr = new byte[iCeil];
            secureRandom.nextBytes(bArr);
            for (int i12 = 0; i12 < iCeil; i12++) {
                int i13 = bArr[i12] & iFloor;
                if (i13 < cArr.length) {
                    sb2.append(cArr[i13]);
                    if (sb2.length() == i11) {
                        return sb2.toString();
                    }
                }
            }
        }
    }
}
