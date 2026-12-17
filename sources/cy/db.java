package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum db implements com.google.protobuf.s0 {
    SCROLLBAR_POSITION_UNKNOWN(0),
    SCROLLBAR_POSITION_LEFT(1),
    SCROLLBAR_POSITION_RIGHT(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15875b;

    db(int i11) {
        this.f15875b = i11;
    }

    public static db a(int i11) {
        if (i11 == 0) {
            return SCROLLBAR_POSITION_UNKNOWN;
        }
        if (i11 == 1) {
            return SCROLLBAR_POSITION_LEFT;
        }
        if (i11 != 2) {
            return null;
        }
        return SCROLLBAR_POSITION_RIGHT;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15875b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
