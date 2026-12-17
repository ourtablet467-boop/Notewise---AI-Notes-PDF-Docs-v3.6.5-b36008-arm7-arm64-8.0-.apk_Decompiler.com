package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum i9 implements com.google.protobuf.s0 {
    TAPE_PATTERN_TYPE_UNKNOWN(0),
    TAPE_PATTERN_TYPE_PLAIN(1),
    TAPE_PATTERN_TYPE_DOT(2),
    TAPE_PATTERN_TYPE_LINE(3),
    TAPE_PATTERN_TYPE_GRID(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15966b;

    i9(int i11) {
        this.f15966b = i11;
    }

    public static i9 a(int i11) {
        if (i11 == 0) {
            return TAPE_PATTERN_TYPE_UNKNOWN;
        }
        if (i11 == 1) {
            return TAPE_PATTERN_TYPE_PLAIN;
        }
        if (i11 == 2) {
            return TAPE_PATTERN_TYPE_DOT;
        }
        if (i11 == 3) {
            return TAPE_PATTERN_TYPE_LINE;
        }
        if (i11 != 4) {
            return null;
        }
        return TAPE_PATTERN_TYPE_GRID;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15966b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
