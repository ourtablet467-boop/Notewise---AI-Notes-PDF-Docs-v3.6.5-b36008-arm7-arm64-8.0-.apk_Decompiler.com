package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum g0 implements com.google.protobuf.s0 {
    EXPORT_FORMAT_UNKNOWN(0),
    EXPORT_FORMAT_PDF(1),
    EXPORT_FORMAT_IMAGE(2),
    EXPORT_FORMAT_NOTEWISE(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15916b;

    g0(int i11) {
        this.f15916b = i11;
    }

    public static g0 a(int i11) {
        if (i11 == 0) {
            return EXPORT_FORMAT_UNKNOWN;
        }
        if (i11 == 1) {
            return EXPORT_FORMAT_PDF;
        }
        if (i11 == 2) {
            return EXPORT_FORMAT_IMAGE;
        }
        if (i11 != 3) {
            return null;
        }
        return EXPORT_FORMAT_NOTEWISE;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15916b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
