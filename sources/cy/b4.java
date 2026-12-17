package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum b4 implements com.google.protobuf.s0 {
    ORIENTATION_UNSPECIFIED(0),
    ORIENTATION_PORTRAIT(1),
    ORIENTATION_LANDSCAPE(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15771b;

    b4(int i11) {
        this.f15771b = i11;
    }

    public static b4 a(int i11) {
        if (i11 == 0) {
            return ORIENTATION_UNSPECIFIED;
        }
        if (i11 == 1) {
            return ORIENTATION_PORTRAIT;
        }
        if (i11 != 2) {
            return null;
        }
        return ORIENTATION_LANDSCAPE;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15771b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
