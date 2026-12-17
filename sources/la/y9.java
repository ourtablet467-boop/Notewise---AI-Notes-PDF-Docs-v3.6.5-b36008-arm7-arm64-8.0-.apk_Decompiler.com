package la;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class y9 {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(Object[] objArr, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (objArr[i12] == null) {
                throw new NullPointerException(n2.q.h(i12, "at index ", new StringBuilder(String.valueOf(i12).length() + 9)));
            }
        }
    }
}
