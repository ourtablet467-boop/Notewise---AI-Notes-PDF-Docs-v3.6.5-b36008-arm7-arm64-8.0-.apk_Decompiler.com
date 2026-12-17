package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum eb implements com.google.protobuf.s0 {
    TOOLBOX_POSITION_UNKNOWN(0),
    TOOLBOX_POSITION_TOP(1),
    TOOLBOX_POSITION_BOTTOM(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15897b;

    eb(int i11) {
        this.f15897b = i11;
    }

    public static eb a(int i11) {
        if (i11 == 0) {
            return TOOLBOX_POSITION_UNKNOWN;
        }
        if (i11 == 1) {
            return TOOLBOX_POSITION_TOP;
        }
        if (i11 != 2) {
            return null;
        }
        return TOOLBOX_POSITION_BOTTOM;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15897b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
