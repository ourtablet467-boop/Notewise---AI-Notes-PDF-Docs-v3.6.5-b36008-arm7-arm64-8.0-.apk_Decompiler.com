package rk;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    private static final int HIGH_PRIORITY_THRESHOLD = 9;
    public static final f INSTANCE = new f();

    private f() {
    }

    public final boolean isHighPriority(int i11) {
        return i11 >= 9;
    }

    public final int toAndroidImportance(int i11) {
        if (i11 >= 9) {
            return 5;
        }
        if (i11 >= 7) {
            return 4;
        }
        if (i11 >= 5) {
            return 3;
        }
        if (i11 >= 3) {
            return 2;
        }
        return i11 >= 1 ? 1 : 0;
    }

    public final int toAndroidPriority(int i11) {
        if (i11 >= 9) {
            return 2;
        }
        if (i11 >= 7) {
            return 1;
        }
        if (i11 >= 5) {
            return 0;
        }
        return i11 >= 3 ? -1 : -2;
    }
}
