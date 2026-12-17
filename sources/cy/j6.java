package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum j6 implements com.google.protobuf.s0 {
    TOGGLE_TAPE_VISIBILITY_RESULT_UNSPECIFIED(0),
    TOGGLE_TAPE_VISIBILITY_RESULT_ALL_TAPES_HIDDEN(1),
    TOGGLE_TAPE_VISIBILITY_RESULT_ALL_TAPES_SHOWN(2),
    TOGGLE_TAPE_VISIBILITY_RESULT_NO_TAPE_FOUND(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15988b;

    j6(int i11) {
        this.f15988b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15988b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
