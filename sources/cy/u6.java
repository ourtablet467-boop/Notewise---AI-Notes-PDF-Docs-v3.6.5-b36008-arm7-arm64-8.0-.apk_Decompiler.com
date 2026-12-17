package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum u6 implements com.google.protobuf.s0 {
    CREATIVE_BRUSH_TYPE_UNKNOWN(0),
    CREATIVE_BRUSH_TYPE_PENCIL(1),
    CREATIVE_BRUSH_TYPE_OIL(2),
    CREATIVE_BRUSH_TYPE_SPILL(3),
    CREATIVE_BRUSH_TYPE_WATERCOLOR(4),
    CREATIVE_BRUSH_TYPE_COMICS(5),
    CREATIVE_BRUSH_TYPE_SCRATCHES(6),
    CREATIVE_BRUSH_TYPE_DOTS(7),
    CREATIVE_BRUSH_TYPE_LEAVES(8),
    CREATIVE_BRUSH_TYPE_CROSS(9),
    CREATIVE_BRUSH_TYPE_GLOW(10),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16191b;

    u6(int i11) {
        this.f16191b = i11;
    }

    public static u6 a(int i11) {
        switch (i11) {
            case 0:
                return CREATIVE_BRUSH_TYPE_UNKNOWN;
            case 1:
                return CREATIVE_BRUSH_TYPE_PENCIL;
            case 2:
                return CREATIVE_BRUSH_TYPE_OIL;
            case 3:
                return CREATIVE_BRUSH_TYPE_SPILL;
            case 4:
                return CREATIVE_BRUSH_TYPE_WATERCOLOR;
            case 5:
                return CREATIVE_BRUSH_TYPE_COMICS;
            case 6:
                return CREATIVE_BRUSH_TYPE_SCRATCHES;
            case 7:
                return CREATIVE_BRUSH_TYPE_DOTS;
            case 8:
                return CREATIVE_BRUSH_TYPE_LEAVES;
            case 9:
                return CREATIVE_BRUSH_TYPE_CROSS;
            case 10:
                return CREATIVE_BRUSH_TYPE_GLOW;
            default:
                return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16191b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
