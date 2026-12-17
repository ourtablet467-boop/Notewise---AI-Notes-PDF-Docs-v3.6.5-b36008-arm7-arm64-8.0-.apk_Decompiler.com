package nr;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum n implements com.google.protobuf.s0 {
    TAP_TOOL_SOURCE_UNKNOWN(0),
    TAP_TOOL_SOURCE_DIRECT(1),
    TAP_TOOL_SOURCE_KEYBOARD_SHORTCUT(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30875b;

    n(int i11) {
        this.f30875b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f30875b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
