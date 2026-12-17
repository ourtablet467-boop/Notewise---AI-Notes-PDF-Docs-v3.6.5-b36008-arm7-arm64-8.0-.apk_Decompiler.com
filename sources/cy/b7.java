package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum b7 implements com.google.protobuf.s0 {
    SHAPE_STRAIGHT_LINE_HEAD_UNKNOWN(0),
    SHAPE_STRAIGHT_LINE_HEAD_NONE(1),
    SHAPE_STRAIGHT_LINE_HEAD_ARROW(2),
    SHAPE_STRAIGHT_LINE_HEAD_TRIANGLE(3),
    SHAPE_STRAIGHT_LINE_HEAD_CIRCLE(4),
    SHAPE_STRAIGHT_LINE_HEAD_RECTANGLE(5),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15780b;

    b7(int i11) {
        this.f15780b = i11;
    }

    public static b7 a(int i11) {
        if (i11 == 0) {
            return SHAPE_STRAIGHT_LINE_HEAD_UNKNOWN;
        }
        if (i11 == 1) {
            return SHAPE_STRAIGHT_LINE_HEAD_NONE;
        }
        if (i11 == 2) {
            return SHAPE_STRAIGHT_LINE_HEAD_ARROW;
        }
        if (i11 == 3) {
            return SHAPE_STRAIGHT_LINE_HEAD_TRIANGLE;
        }
        if (i11 == 4) {
            return SHAPE_STRAIGHT_LINE_HEAD_CIRCLE;
        }
        if (i11 != 5) {
            return null;
        }
        return SHAPE_STRAIGHT_LINE_HEAD_RECTANGLE;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15780b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
