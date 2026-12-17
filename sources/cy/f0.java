package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum f0 implements com.google.protobuf.s0 {
    /* JADX INFO: Fake field, exist only in values array */
    REQUEST_EMAIL_OTP_REASON_UNKNOWN(0),
    /* JADX INFO: Fake field, exist only in values array */
    REQUEST_EMAIL_OTP_REASON_CREATE_BUSINESS(1),
    REQUEST_EMAIL_OTP_REASON_GET_UNLIMITED_LICENSE(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15901b;

    f0(int i11) {
        this.f15901b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15901b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
