package na;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class ee {
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static void a(int i11, int i12, int i13) {
        if (i11 < 0 || i12 > i13) {
            StringBuilder sbN = n2.q.n(i11, i12, "startIndex: ", ", endIndex: ", ", size: ");
            sbN.append(i13);
            throw new IndexOutOfBoundsException(sbN.toString());
        }
        if (i11 > i12) {
            throw new IllegalArgumentException(a2.b.e(i11, "startIndex: ", i12, " > endIndex: "));
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static void b(int i11, int i12, int i13) {
        if (i11 < 0 || i12 > i13) {
            StringBuilder sbN = n2.q.n(i11, i12, "fromIndex: ", ", toIndex: ", ", size: ");
            sbN.append(i13);
            throw new IndexOutOfBoundsException(sbN.toString());
        }
        if (i11 > i12) {
            throw new IllegalArgumentException(a2.b.e(i11, "fromIndex: ", i12, " > toIndex: "));
        }
    }
}
