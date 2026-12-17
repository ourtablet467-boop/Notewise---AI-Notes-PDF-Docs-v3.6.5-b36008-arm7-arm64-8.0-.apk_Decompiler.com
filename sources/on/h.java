package on;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum h implements s0 {
    ENTER_OTP_ERROR_UNKNOWN(0),
    ENTER_OTP_ERROR_INVALID_OTP(1),
    ENTER_OTP_ERROR_OTP_EXPIRED(2),
    ENTER_OTP_ERROR_BUSINESS_NO_QUOTA(3),
    ENTER_OTP_ERROR_INVALID_BUSINESS(4),
    ENTER_OTP_ERROR_FORBIDDEN_BY_BUSINESS_POLICY(5),
    ENTER_OTP_ERROR_TOO_MANY_REQUEST(6),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33424b;

    h(int i11) {
        this.f33424b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f33424b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
