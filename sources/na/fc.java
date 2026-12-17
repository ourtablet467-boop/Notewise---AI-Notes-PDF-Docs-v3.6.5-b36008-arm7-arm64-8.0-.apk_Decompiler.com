package na;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class fc {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(String str, boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static void b(int i11, int i12, String str) {
        String str2;
        if (i11 < 0 || i11 >= i12) {
            if (i11 < 0) {
                str2 = str + " (" + i11 + ") must not be negative";
            } else {
                if (i12 < 0) {
                    throw new IllegalArgumentException(n2.q.g(i12, "negative size: "));
                }
                str2 = str + " (" + i11 + ") must be less than size (" + i12 + ")";
            }
            throw new IndexOutOfBoundsException(str2);
        }
    }
}
