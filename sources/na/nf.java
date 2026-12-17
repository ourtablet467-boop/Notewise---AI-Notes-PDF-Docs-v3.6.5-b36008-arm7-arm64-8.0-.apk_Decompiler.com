package na;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class nf {
    public static long a(n2.r rVar, int i11, int i12) {
        rVar.M(i11);
        if (rVar.a() < 5) {
            return -9223372036854775807L;
        }
        int iM = rVar.m();
        if ((8388608 & iM) == 0 && ((2096896 & iM) >> 8) == i12) {
            if ((iM & 32) == 0 || rVar.z() < 7 || rVar.a() < 7 || (rVar.z() & 16) != 16) {
                return -9223372036854775807L;
            }
            byte[] bArr = new byte[6];
            rVar.k(bArr, 0, 6);
            return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((((long) bArr[4]) & 255) >> 7);
        }
        return -9223372036854775807L;
    }
}
