package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum o1 implements com.google.protobuf.s0 {
    IMPORT_ERROR_REASON_UNKNOWN(0),
    IMPORT_ERROR_REASON_UNSUPPORTED_SIZE(1),
    IMPORT_ERROR_REASON_UNSUPPORTED_FILE_FORMAT(2),
    IMPORT_ERROR_REASON_TOO_MANY_PAGES(3),
    IMPORT_ERROR_REASON_FILE_TOO_BIG(4),
    IMPORT_ERROR_REASON_ENCRYPTED_DOCUMENT(5),
    IMPORT_ERROR_REASON_PASSWORD_INCORRECT(6),
    IMPORT_ERROR_REASON_TOO_MANY_ZIP_FILES(7),
    IMPORT_ERROR_REASON_NO_FILE_FOUND(8),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16077b;

    o1(int i11) {
        this.f16077b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16077b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
