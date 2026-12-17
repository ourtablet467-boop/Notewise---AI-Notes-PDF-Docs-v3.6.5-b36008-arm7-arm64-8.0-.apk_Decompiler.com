package na;

import es.wMBu.UeRcSHE;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y0 {
    public static void a(int i11, int i12) {
        String strA;
        if (i11 < 0 || i11 >= i12) {
            if (i11 < 0) {
                strA = z0.a("%s (%s) must not be negative", "index", Integer.valueOf(i11));
            } else {
                if (i12 < 0) {
                    throw new IllegalArgumentException(n2.q.g(i12, "negative size: "));
                }
                strA = z0.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i11), Integer.valueOf(i12));
            }
            throw new IndexOutOfBoundsException(strA);
        }
    }

    public static void b(int i11, int i12) {
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(d(i11, i12, "index"));
        }
    }

    public static String d(int i11, int i12, String str) {
        if (i11 < 0) {
            return z0.a("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return z0.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IllegalArgumentException(n2.q.g(i12, "negative size: "));
    }

    public static void c(int i11, int i12, int i13) {
        String strD;
        if (i11 < 0 || i12 < i11 || i12 > i13) {
            if (i11 < 0 || i11 > i13) {
                strD = d(i11, i13, UeRcSHE.GOnqGlmFIa);
            } else {
                strD = (i12 < 0 || i12 > i13) ? d(i12, i13, "end index") : z0.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i12), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(strD);
        }
    }
}
