package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum h9 implements com.google.protobuf.s0 {
    STROKE_STRAIGHT_LINE_MODE_UNKNOWN(0),
    STROKE_STRAIGHT_LINE_MODE_ALWAYS(1),
    STROKE_STRAIGHT_LINE_MODE_NEVER(2),
    STROKE_STRAIGHT_LINE_MODE_HOLD_TO_DRAW(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15941b;

    h9(int i11) {
        this.f15941b = i11;
    }

    public static h9 a(int i11) {
        if (i11 == 0) {
            return STROKE_STRAIGHT_LINE_MODE_UNKNOWN;
        }
        if (i11 == 1) {
            return STROKE_STRAIGHT_LINE_MODE_ALWAYS;
        }
        if (i11 == 2) {
            return STROKE_STRAIGHT_LINE_MODE_NEVER;
        }
        if (i11 != 3) {
            return null;
        }
        return STROKE_STRAIGHT_LINE_MODE_HOLD_TO_DRAW;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15941b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
