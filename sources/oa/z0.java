package oa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class z0 {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(byte b11, byte b12, byte b13, byte b14, char[] cArr, int i11) {
        if (!d(b12)) {
            if ((((b12 + 112) + (b11 << 28)) >> 30) == 0 && !d(b13) && !d(b14)) {
                int i12 = ((b11 & 7) << 18) | ((b12 & 63) << 12) | ((b13 & 63) << 6) | (b14 & 63);
                cArr[i11] = (char) ((i12 >>> 10) + 55232);
                cArr[i11 + 1] = (char) ((i12 & 1023) + 56320);
                return;
            }
        }
        throw new IllegalArgumentException("Invalid UTF-8");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void b(byte b11, byte b12, byte b13, char[] cArr, int i11) {
        if (!d(b12) && (b11 != -32 || b12 >= -96)) {
            if (b11 != -19 || b12 < -96) {
                if (!d(b13)) {
                    cArr[i11] = (char) (((b11 & 15) << 12) | ((b12 & 63) << 6) | (b13 & 63));
                    return;
                }
            }
        }
        throw new IllegalArgumentException("Invalid UTF-8");
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static void c(byte b11, byte b12, char[] cArr, int i11) {
        if (b11 < -62) {
            throw new IllegalArgumentException("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
        }
        if (d(b12)) {
            throw new IllegalArgumentException("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
        }
        cArr[i11] = (char) (((b11 & 31) << 6) | (b12 & 63));
    }

    public static boolean d(byte b11) {
        return b11 > -65;
    }
}
