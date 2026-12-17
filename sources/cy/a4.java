package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum a4 implements com.google.protobuf.s0 {
    OCR_STATUS_UNKNOWN(0),
    OCR_STATUS_PENDING(1),
    OCR_STATUS_PROCESSING(2),
    OCR_STATUS_COMPLETE(3),
    OCR_STATUS_FAILED(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15731b;

    a4(int i11) {
        this.f15731b = i11;
    }

    public static a4 a(int i11) {
        if (i11 == 0) {
            return OCR_STATUS_UNKNOWN;
        }
        if (i11 == 1) {
            return OCR_STATUS_PENDING;
        }
        if (i11 == 2) {
            return OCR_STATUS_PROCESSING;
        }
        if (i11 == 3) {
            return OCR_STATUS_COMPLETE;
        }
        if (i11 != 4) {
            return null;
        }
        return OCR_STATUS_FAILED;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15731b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
