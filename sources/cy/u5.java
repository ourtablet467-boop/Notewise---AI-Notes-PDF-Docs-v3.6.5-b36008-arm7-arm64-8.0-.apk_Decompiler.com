package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum u5 implements com.google.protobuf.s0 {
    PAGE_ROTATION_UNKNOWN(0),
    PAGE_ROTATION_0(1),
    PAGE_ROTATION_90(2),
    PAGE_ROTATION_180(3),
    PAGE_ROTATION_270(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16178b;

    u5(int i11) {
        this.f16178b = i11;
    }

    public static u5 a(int i11) {
        if (i11 == 0) {
            return PAGE_ROTATION_UNKNOWN;
        }
        if (i11 == 1) {
            return PAGE_ROTATION_0;
        }
        if (i11 == 2) {
            return PAGE_ROTATION_90;
        }
        if (i11 == 3) {
            return PAGE_ROTATION_180;
        }
        if (i11 != 4) {
            return null;
        }
        return PAGE_ROTATION_270;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16178b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
