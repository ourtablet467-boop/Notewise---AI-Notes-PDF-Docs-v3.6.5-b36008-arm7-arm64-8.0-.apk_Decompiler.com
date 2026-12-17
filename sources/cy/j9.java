package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum j9 implements com.google.protobuf.s0 {
    TOOL_TYPE_UNKNOWN(0),
    TOOL_TYPE_PEN(1),
    TOOL_TYPE_HIGHLIGHTER(2),
    TOOL_TYPE_ERASER(3),
    TOOL_TYPE_LASSO(4),
    TOOL_TYPE_SHAPE(5),
    TOOL_TYPE_IMAGE(6),
    TOOL_TYPE_TEXT(7),
    TOOL_TYPE_LIBRARY(8),
    TOOL_TYPE_POINTER(9),
    TOOL_TYPE_TABLE(10),
    TOOL_TYPE_RULER(11),
    TOOL_TYPE_AUDIO(12),
    TOOL_TYPE_ZOOMBOX(13),
    TOOL_TYPE_TAPE(14),
    TOOL_TYPE_STICKY_NOTE(15),
    TOOL_TYPE_CREATIVE_BRUSH(16),
    TOOL_TYPE_STICKER(17),
    TOOL_TYPE_WIDGET(18),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16009b;

    j9(int i11) {
        this.f16009b = i11;
    }

    public static j9 a(int i11) {
        switch (i11) {
            case 0:
                return TOOL_TYPE_UNKNOWN;
            case 1:
                return TOOL_TYPE_PEN;
            case 2:
                return TOOL_TYPE_HIGHLIGHTER;
            case 3:
                return TOOL_TYPE_ERASER;
            case 4:
                return TOOL_TYPE_LASSO;
            case 5:
                return TOOL_TYPE_SHAPE;
            case 6:
                return TOOL_TYPE_IMAGE;
            case 7:
                return TOOL_TYPE_TEXT;
            case 8:
                return TOOL_TYPE_LIBRARY;
            case 9:
                return TOOL_TYPE_POINTER;
            case 10:
                return TOOL_TYPE_TABLE;
            case 11:
                return TOOL_TYPE_RULER;
            case 12:
                return TOOL_TYPE_AUDIO;
            case 13:
                return TOOL_TYPE_ZOOMBOX;
            case 14:
                return TOOL_TYPE_TAPE;
            case 15:
                return TOOL_TYPE_STICKY_NOTE;
            case 16:
                return TOOL_TYPE_CREATIVE_BRUSH;
            case 17:
                return TOOL_TYPE_STICKER;
            case 18:
                return TOOL_TYPE_WIDGET;
            default:
                return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16009b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
