package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum c7 implements com.google.protobuf.s0 {
    SHAPE_TYPE_UNKNOWN(0),
    SHAPE_TYPE_OVAL(1),
    SHAPE_TYPE_TRIANGLE(2),
    SHAPE_TYPE_RECTANGLE(3),
    SHAPE_TYPE_STRAIGHT_LINE(4),
    SHAPE_TYPE_ARROW(5),
    SHAPE_TYPE_STAR(6),
    SHAPE_TYPE_PARALLELOGRAM(7),
    SHAPE_TYPE_DIAMOND(8),
    SHAPE_TYPE_TRAPEZOID(9),
    SHAPE_TYPE_CAN(10),
    SHAPE_TYPE_STRAIGHT_LINE_ARROW(11),
    SHAPE_TYPE_POLYGON(12),
    SHAPE_TYPE_FREEFORM(13),
    SHAPE_TYPE_COORDINATE_SYSTEM(14),
    SHAPE_TYPE_CURVE(15),
    SHAPE_TYPE_SINUSOID(16),
    SHAPE_TYPE_SINUSOID_COSINE_PHASE(17),
    SHAPE_TYPE_PARABOLA(18),
    SHAPE_TYPE_CUBIC_CURVE(19),
    SHAPE_TYPE_PIE(20),
    SHAPE_TYPE_SPHERE(21),
    SHAPE_TYPE_PYRAMID(22),
    SHAPE_TYPE_PRISM(23),
    SHAPE_TYPE_CUBE(24),
    SHAPE_TYPE_CONE(25),
    SHAPE_TYPE_HEMISPHERE(26),
    SHAPE_TYPE_HEART(27),
    SHAPE_TYPE_RECTANGLE_CALLOUT(28),
    SHAPE_TYPE_OVAL_CALLOUT(29),
    SHAPE_TYPE_CLOUD_CALLOUT(30),
    SHAPE_TYPE_CURLY_BRACKET(31),
    SHAPE_TYPE_VECTOR(32),
    SHAPE_TYPE_ARC(33),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15824b;

    c7(int i11) {
        this.f15824b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static c7 a(int i11) {
        switch (i11) {
            case 0:
                return SHAPE_TYPE_UNKNOWN;
            case 1:
                return SHAPE_TYPE_OVAL;
            case 2:
                return SHAPE_TYPE_TRIANGLE;
            case 3:
                return SHAPE_TYPE_RECTANGLE;
            case 4:
                return SHAPE_TYPE_STRAIGHT_LINE;
            case 5:
                return SHAPE_TYPE_ARROW;
            case 6:
                return SHAPE_TYPE_STAR;
            case 7:
                return SHAPE_TYPE_PARALLELOGRAM;
            case 8:
                return SHAPE_TYPE_DIAMOND;
            case 9:
                return SHAPE_TYPE_TRAPEZOID;
            case 10:
                return SHAPE_TYPE_CAN;
            case 11:
                return SHAPE_TYPE_STRAIGHT_LINE_ARROW;
            case 12:
                return SHAPE_TYPE_POLYGON;
            case 13:
                return SHAPE_TYPE_FREEFORM;
            case 14:
                return SHAPE_TYPE_COORDINATE_SYSTEM;
            case 15:
                return SHAPE_TYPE_CURVE;
            case 16:
                return SHAPE_TYPE_SINUSOID;
            case 17:
                return SHAPE_TYPE_SINUSOID_COSINE_PHASE;
            case 18:
                return SHAPE_TYPE_PARABOLA;
            case 19:
                return SHAPE_TYPE_CUBIC_CURVE;
            case 20:
                return SHAPE_TYPE_PIE;
            case 21:
                return SHAPE_TYPE_SPHERE;
            case 22:
                return SHAPE_TYPE_PYRAMID;
            case 23:
                return SHAPE_TYPE_PRISM;
            case 24:
                return SHAPE_TYPE_CUBE;
            case 25:
                return SHAPE_TYPE_CONE;
            case 26:
                return SHAPE_TYPE_HEMISPHERE;
            case 27:
                return SHAPE_TYPE_HEART;
            case 28:
                return SHAPE_TYPE_RECTANGLE_CALLOUT;
            case 29:
                return SHAPE_TYPE_OVAL_CALLOUT;
            case 30:
                return SHAPE_TYPE_CLOUD_CALLOUT;
            case 31:
                return SHAPE_TYPE_CURLY_BRACKET;
            case 32:
                return SHAPE_TYPE_VECTOR;
            case 33:
                return SHAPE_TYPE_ARC;
            default:
                return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15824b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
