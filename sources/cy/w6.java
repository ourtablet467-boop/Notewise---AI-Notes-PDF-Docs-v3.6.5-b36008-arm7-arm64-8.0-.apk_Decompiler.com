package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum w6 implements com.google.protobuf.s0 {
    HIGHLIGHTER_LINE_CAP_TYPE_UNKNOWN(0),
    HIGHLIGHTER_LINE_CAP_TYPE_ROUND(1),
    HIGHLIGHTER_LINE_CAP_TYPE_SQUARE(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16209b;

    w6(int i11) {
        this.f16209b = i11;
    }

    public static w6 a(int i11) {
        if (i11 == 0) {
            return HIGHLIGHTER_LINE_CAP_TYPE_UNKNOWN;
        }
        if (i11 == 1) {
            return HIGHLIGHTER_LINE_CAP_TYPE_ROUND;
        }
        if (i11 != 2) {
            return null;
        }
        return HIGHLIGHTER_LINE_CAP_TYPE_SQUARE;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16209b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
