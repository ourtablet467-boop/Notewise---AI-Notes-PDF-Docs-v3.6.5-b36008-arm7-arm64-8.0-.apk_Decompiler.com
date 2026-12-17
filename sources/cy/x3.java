package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum x3 implements com.google.protobuf.s0 {
    OCR_FAILURE_REASON_UNKNOWN(0),
    OCR_FAILURE_REASON_PROCESSING_FAILED(1),
    OCR_FAILURE_REASON_INVALID_IMAGE(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16244b;

    x3(int i11) {
        this.f16244b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16244b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
