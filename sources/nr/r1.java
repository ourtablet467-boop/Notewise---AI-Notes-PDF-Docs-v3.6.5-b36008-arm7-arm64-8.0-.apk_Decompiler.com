package nr;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum r1 implements com.google.protobuf.s0 {
    SELECTION_CONTROL_TEXT_CONTENT_EDITING_OPERATION_UNKNOWN(0),
    SELECTION_CONTROL_TEXT_CONTENT_EDITING_OPERATION_START_EDITING(1),
    SELECTION_CONTROL_TEXT_CONTENT_EDITING_OPERATION_END_EDITING(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30911b;

    r1(int i11) {
        this.f30911b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f30911b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
