package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum y6 implements com.google.protobuf.s0 {
    LINE_TYPE_UNKNOWN(0),
    LINE_TYPE_SOLID(1),
    LINE_TYPE_DOT(2),
    f16271f(3),
    LINE_TYPE_SPARSE_DASH(4),
    LINE_TYPE_DOT_DASH(5),
    LINE_TYPE_SHORT_LONG_DASH(6),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16276b;

    y6(int i11) {
        this.f16276b = i11;
    }

    public static y6 a(int i11) {
        switch (i11) {
            case 0:
                return LINE_TYPE_UNKNOWN;
            case 1:
                return LINE_TYPE_SOLID;
            case 2:
                return LINE_TYPE_DOT;
            case 3:
                return f16271f;
            case 4:
                return LINE_TYPE_SPARSE_DASH;
            case 5:
                return LINE_TYPE_DOT_DASH;
            case 6:
                return LINE_TYPE_SHORT_LONG_DASH;
            default:
                return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16276b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
