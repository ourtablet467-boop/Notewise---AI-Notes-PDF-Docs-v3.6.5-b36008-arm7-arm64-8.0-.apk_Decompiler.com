package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum d4 implements com.google.protobuf.s0 {
    PAGE_SCROLL_DIRECTION_UNKNOWN(0),
    PAGE_SCROLL_DIRECTION_VERTICAL(1),
    PAGE_SCROLL_DIRECTION_HORIZONTAL(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15869b;

    d4(int i11) {
        this.f15869b = i11;
    }

    public static d4 a(int i11) {
        if (i11 == 0) {
            return PAGE_SCROLL_DIRECTION_UNKNOWN;
        }
        if (i11 == 1) {
            return PAGE_SCROLL_DIRECTION_VERTICAL;
        }
        if (i11 != 2) {
            return null;
        }
        return PAGE_SCROLL_DIRECTION_HORIZONTAL;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15869b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
