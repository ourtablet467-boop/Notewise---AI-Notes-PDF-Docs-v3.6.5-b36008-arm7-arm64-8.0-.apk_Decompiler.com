package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum a8 implements com.google.protobuf.s0 {
    RULER_TOOL_TRIANGLE_TYPE_UNKNOWN(0),
    RULER_TOOL_TRIANGLE_TYPE_45(1),
    RULER_TOOL_TRIANGLE_TYPE_30_60(2),
    RULER_TOOL_TRIANGLE_TYPE_60_30(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15758b;

    a8(int i11) {
        this.f15758b = i11;
    }

    public static a8 a(int i11) {
        if (i11 == 0) {
            return RULER_TOOL_TRIANGLE_TYPE_UNKNOWN;
        }
        if (i11 == 1) {
            return RULER_TOOL_TRIANGLE_TYPE_45;
        }
        if (i11 == 2) {
            return RULER_TOOL_TRIANGLE_TYPE_30_60;
        }
        if (i11 != 3) {
            return null;
        }
        return RULER_TOOL_TRIANGLE_TYPE_60_30;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15758b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
