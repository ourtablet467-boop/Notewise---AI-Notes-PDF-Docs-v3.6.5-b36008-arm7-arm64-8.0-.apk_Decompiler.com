package la;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static byte[] a(String str, String str2, String str3, byte[] bArr, int i11, boolean z5) {
        if (i11 < 16) {
            return new byte[0];
        }
        if (str == null || str.length() < i11) {
            return new byte[0];
        }
        if (str2 == null || str2.length() < i11) {
            return new byte[0];
        }
        if (str3 == null || str3.length() < i11) {
            return new byte[0];
        }
        byte[] bArrB = e0.b(str);
        byte[] bArrB2 = e0.b(str2);
        byte[] bArrB3 = e0.b(str3);
        int length = bArrB.length;
        int length2 = bArrB2.length;
        int length3 = bArrB3.length;
        if (length2 < length) {
            length = length2;
        }
        if (length3 >= length) {
            length3 = length;
        }
        if (!(bArr.length >= 16) || !(length3 >= 16)) {
            throw new IllegalArgumentException("key length must be more than 128bit.");
        }
        char[] cArr = new char[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            cArr[i12] = (char) ((bArrB[i12] ^ bArrB2[i12]) ^ bArrB3[i12]);
        }
        return !z5 ? ai.a.a(cArr, bArr, i11 * 8, false) : ai.a.a(cArr, bArr, i11 * 8, true);
    }
}
