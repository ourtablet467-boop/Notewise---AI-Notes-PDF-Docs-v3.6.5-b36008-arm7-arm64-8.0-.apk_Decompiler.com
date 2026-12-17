package la;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f27619a = 2;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(int i11, String str, String str2, Object... objArr) {
        if (z.d.e(i11) >= z.d.e(f27619a)) {
            if (objArr.length > 0) {
                String.format(str2, objArr);
            }
            if (z.d.e(i11) == 2) {
                throw new IllegalStateException("Trying to log something on level NONE");
            }
        }
    }

    public static boolean b() {
        return z.d.e(f27619a) >= 0;
    }
}
