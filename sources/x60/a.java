package x60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f45092a;

    static {
        b(0, 1);
        b(0, 2);
        b(0, 3);
        b(0, 4);
        b(1, 1);
        b(1, 2);
        b(1, 3);
        b(1, 4);
        b(2, 1);
        b(2, 2);
        b(2, 3);
        b(2, 4);
        b(3, 1);
        b(3, 2);
        b(3, 3);
        b(3, 4);
        b(4, 1);
        f45092a = b(4, 2);
        b(4, 3);
        b(4, 4);
        b(5, 1);
        b(5, 2);
        b(5, 3);
        b(5, 4);
        b(6, 1);
        b(6, 2);
        b(6, 3);
        b(6, 4);
        b(7, 1);
        b(7, 2);
        b(7, 3);
        b(7, 4);
    }

    public static final int a(int i11) {
        return (i11 >> 3) + 1;
    }

    public static final int b(int i11, int i12) {
        if (i12 <= 0 || i12 >= 512) {
            throw new UnsupportedOperationException("Channels count should be 1..511");
        }
        if (i11 < 0 || i11 >= 8) {
            throw new UnsupportedOperationException("Data type depth should be 0..7");
        }
        return (i11 & 7) + ((i12 - 1) << 3);
    }
}
