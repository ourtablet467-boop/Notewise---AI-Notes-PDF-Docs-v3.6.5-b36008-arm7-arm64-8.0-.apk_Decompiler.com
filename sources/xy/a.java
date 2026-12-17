package xy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum a implements com.google.protobuf.s0 {
    PEN_TYPE_UNKNOWN(0),
    PEN_TYPE_FOUNTAIN_PEN(1),
    PEN_TYPE_BALL_PEN(2),
    PEN_TYPE_CALLIGRAPHY_PEN(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f45733b;

    a(int i11) {
        this.f45733b = i11;
    }

    public static a a(int i11) {
        if (i11 == 0) {
            return PEN_TYPE_UNKNOWN;
        }
        if (i11 == 1) {
            return PEN_TYPE_FOUNTAIN_PEN;
        }
        if (i11 == 2) {
            return PEN_TYPE_BALL_PEN;
        }
        if (i11 != 3) {
            return null;
        }
        return PEN_TYPE_CALLIGRAPHY_PEN;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f45733b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
