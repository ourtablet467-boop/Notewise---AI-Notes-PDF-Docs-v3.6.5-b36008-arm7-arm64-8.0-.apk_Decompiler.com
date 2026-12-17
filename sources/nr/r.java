package nr;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum r implements com.google.protobuf.s0 {
    ZOOM_FIT_MODE_UNKNOWN(0),
    ZOOM_FIT_MODE_TOGGLE(1),
    ZOOM_FIT_MODE_WIDTH(2),
    ZOOM_FIT_MODE_HEIGHT(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30898b;

    r(int i11) {
        this.f30898b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f30898b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
