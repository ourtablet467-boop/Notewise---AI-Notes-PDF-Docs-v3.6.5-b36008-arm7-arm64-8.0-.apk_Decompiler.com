package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum s implements com.google.protobuf.s0 {
    SKETCH_BLOCK_TYPE_UNKNOWN(0),
    SKETCH_BLOCK_TYPE_PEN_BLOCK(1),
    SKETCH_BLOCK_TYPE_HIGHLIGHTER_BLOCK(2),
    SKETCH_BLOCK_TYPE_SHAPE_BLOCK(3),
    SKETCH_BLOCK_TYPE_IMAGE_BLOCK(4),
    SKETCH_BLOCK_TYPE_TEXT_BLOCK(5),
    SKETCH_BLOCK_TYPE_TABLE_BLOCK(6),
    SKETCH_BLOCK_TYPE_TAPE_BLOCK(7),
    SKETCH_BLOCK_TYPE_STICKY_NOTE_BLOCK(8),
    SKETCH_BLOCK_TYPE_CREATIVE_BRUSH_BLOCK(9),
    f16135m(10),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16138b;

    s(int i11) {
        this.f16138b = i11;
    }

    public static s a(int i11) {
        switch (i11) {
            case 0:
                return SKETCH_BLOCK_TYPE_UNKNOWN;
            case 1:
                return SKETCH_BLOCK_TYPE_PEN_BLOCK;
            case 2:
                return SKETCH_BLOCK_TYPE_HIGHLIGHTER_BLOCK;
            case 3:
                return SKETCH_BLOCK_TYPE_SHAPE_BLOCK;
            case 4:
                return SKETCH_BLOCK_TYPE_IMAGE_BLOCK;
            case 5:
                return SKETCH_BLOCK_TYPE_TEXT_BLOCK;
            case 6:
                return SKETCH_BLOCK_TYPE_TABLE_BLOCK;
            case 7:
                return SKETCH_BLOCK_TYPE_TAPE_BLOCK;
            case 8:
                return SKETCH_BLOCK_TYPE_STICKY_NOTE_BLOCK;
            case 9:
                return SKETCH_BLOCK_TYPE_CREATIVE_BRUSH_BLOCK;
            case 10:
                return f16135m;
            default:
                return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16138b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
