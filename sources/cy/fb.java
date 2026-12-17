package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum fb implements com.google.protobuf.s0 {
    ZOOM_CONTROL_POSITION_UNKNOWN(0),
    ZOOM_CONTROL_POSITION_TOP_LEFT(1),
    ZOOM_CONTROL_POSITION_TOP_RIGHT(2),
    ZOOM_CONTROL_POSITION_TOP_CENTER(3),
    ZOOM_CONTROL_POSITION_HIDDEN(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15909b;

    fb(int i11) {
        this.f15909b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15909b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
