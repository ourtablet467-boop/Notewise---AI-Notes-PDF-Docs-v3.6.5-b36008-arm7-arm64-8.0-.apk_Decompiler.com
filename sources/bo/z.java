package bo;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum z implements s0 {
    BLOCK_TYPE_UNKNOWN(0),
    BLOCK_TYPE_PEN(1),
    BLOCK_TYPE_HIGHLIGHTER(2),
    BLOCK_TYPE_SHAPE(3),
    BLOCK_TYPE_IMAGE(4),
    BLOCK_TYPE_TEXT(5),
    BLOCK_TYPE_TABLE(6),
    BLOCK_TYPE_TAPE(7),
    BLOCK_TYPE_STICKY_NOTE(8),
    BLOCK_TYPE_CREATIVE_BRUSH(9),
    BLOCK_TYPE_WIDGET(10),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3339b;

    z(int i11) {
        this.f3339b = i11;
    }

    public static z a(int i11) {
        switch (i11) {
            case 0:
                return BLOCK_TYPE_UNKNOWN;
            case 1:
                return BLOCK_TYPE_PEN;
            case 2:
                return BLOCK_TYPE_HIGHLIGHTER;
            case 3:
                return BLOCK_TYPE_SHAPE;
            case 4:
                return BLOCK_TYPE_IMAGE;
            case 5:
                return BLOCK_TYPE_TEXT;
            case 6:
                return BLOCK_TYPE_TABLE;
            case 7:
                return BLOCK_TYPE_TAPE;
            case 8:
                return BLOCK_TYPE_STICKY_NOTE;
            case 9:
                return BLOCK_TYPE_CREATIVE_BRUSH;
            case 10:
                return BLOCK_TYPE_WIDGET;
            default:
                return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f3339b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
