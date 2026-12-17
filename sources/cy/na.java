package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum na implements com.google.protobuf.s0 {
    STATIC_FILE_TYPE_UNKNOWN(0),
    STATIC_FILE_TYPE_IMAGE(1),
    STATIC_FILE_TYPE_PDF(2),
    STATIC_FILE_TYPE_AUDIO_RECORDING(3),
    STATIC_FILE_TYPE_VIDEO(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16066b;

    na(int i11) {
        this.f16066b = i11;
    }

    public static na a(int i11) {
        if (i11 == 0) {
            return STATIC_FILE_TYPE_UNKNOWN;
        }
        if (i11 == 1) {
            return STATIC_FILE_TYPE_IMAGE;
        }
        if (i11 == 2) {
            return STATIC_FILE_TYPE_PDF;
        }
        if (i11 == 3) {
            return STATIC_FILE_TYPE_AUDIO_RECORDING;
        }
        if (i11 != 4) {
            return null;
        }
        return STATIC_FILE_TYPE_VIDEO;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16066b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
