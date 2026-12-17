package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum t2 implements com.google.protobuf.s0 {
    STYLUS_ACTION_UNKNOWN(0),
    STYLUS_ACTION_DISABLED(1),
    STYLUS_ACTION_SWITCH_TO_LAST_USED(2),
    STYLUS_ACTION_SWITCH_TO_ERASER(3),
    STYLUS_ACTION_SWITCH_TO_HIGHLIGHTER(4),
    STYLUS_ACTION_SWITCH_TO_PEN(5),
    STYLUS_ACTION_SWITCH_TO_LASSO(6),
    STYLUS_ACTION_SWITCH_TO_POINTER(7),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16155b;

    t2(int i11) {
        this.f16155b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static t2 a(int i11) {
        switch (i11) {
            case 0:
                return STYLUS_ACTION_UNKNOWN;
            case 1:
                return STYLUS_ACTION_DISABLED;
            case 2:
                return STYLUS_ACTION_SWITCH_TO_LAST_USED;
            case 3:
                return STYLUS_ACTION_SWITCH_TO_ERASER;
            case 4:
                return STYLUS_ACTION_SWITCH_TO_HIGHLIGHTER;
            case 5:
                return STYLUS_ACTION_SWITCH_TO_PEN;
            case 6:
                return STYLUS_ACTION_SWITCH_TO_LASSO;
            case 7:
                return STYLUS_ACTION_SWITCH_TO_POINTER;
            default:
                return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16155b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
