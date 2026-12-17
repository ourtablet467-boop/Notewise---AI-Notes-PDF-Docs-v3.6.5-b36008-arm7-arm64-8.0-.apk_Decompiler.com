package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum s2 implements com.google.protobuf.s0 {
    SINGLE_FINGER_INPUT_TYPE_UNSPECIFIED(0),
    SINGLE_FINGER_INPUT_TYPE_IGNORED(1),
    SINGLE_FINGER_INPUT_TYPE_DRAW(2),
    SINGLE_FINGER_INPUT_TYPE_SCROLL(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16145b;

    s2(int i11) {
        this.f16145b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16145b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
