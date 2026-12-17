package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum pa implements com.google.protobuf.s0 {
    VA_UNKNOWN(0),
    VA_TOP(1),
    VA_MIDDLE(2),
    VA_BOTTOM(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16104b;

    pa(int i11) {
        this.f16104b = i11;
    }

    public static pa a(int i11) {
        if (i11 == 0) {
            return VA_UNKNOWN;
        }
        if (i11 == 1) {
            return VA_TOP;
        }
        if (i11 == 2) {
            return VA_MIDDLE;
        }
        if (i11 != 3) {
            return null;
        }
        return VA_BOTTOM;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16104b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
