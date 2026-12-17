package na;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class lc {
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static void a(int i11, int i12) {
        String strA;
        if (i11 < 0 || i11 >= i12) {
            if (i11 < 0) {
                strA = mc.a("%s (%s) must not be negative", "index", Integer.valueOf(i11));
            } else {
                if (i12 < 0) {
                    throw new IllegalArgumentException(n2.q.h(i12, "negative size: ", new StringBuilder(String.valueOf(i12).length() + 15)));
                }
                strA = mc.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i11), Integer.valueOf(i12));
            }
            throw new IndexOutOfBoundsException(strA);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void b(int i11, int i12, int i13) {
        String strC;
        if (i11 < 0 || i12 < i11 || i12 > i13) {
            if (i11 < 0 || i11 > i13) {
                strC = c(i11, i13, "start index");
            } else {
                strC = (i12 < 0 || i12 > i13) ? c(i12, i13, "end index") : mc.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i12), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(strC);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static String c(int i11, int i12, String str) {
        if (i11 < 0) {
            return mc.a("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return mc.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IllegalArgumentException(n2.q.h(i12, "negative size: ", new StringBuilder(String.valueOf(i12).length() + 15)));
    }
}
