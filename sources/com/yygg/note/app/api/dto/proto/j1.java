package com.yygg.note.app.api.dto.proto;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum j1 implements com.google.protobuf.s0 {
    WIRE_VERIFY_EMAIL_OTP_ERROR_UNKNOWN(0),
    WIRE_VERIFY_EMAIL_OTP_ERROR_INVALID_OTP(1),
    WIRE_VERIFY_EMAIL_OTP_ERROR_OTP_EXPIRED(2),
    WIRE_VERIFY_EMAIL_OTP_ERROR_BUSINESS_NO_QUOTA(3),
    WIRE_VERIFY_EMAIL_OTP_ERROR_INVALID_BUSINESS(4),
    WIRE_VERIFY_EMAIL_OTP_ERROR_FORBIDDEN_BY_BUSINESS_POLICY(5),
    UNRECOGNIZED(-1);

    public static final int WIRE_VERIFY_EMAIL_OTP_ERROR_BUSINESS_NO_QUOTA_VALUE = 3;
    public static final int WIRE_VERIFY_EMAIL_OTP_ERROR_FORBIDDEN_BY_BUSINESS_POLICY_VALUE = 5;
    public static final int WIRE_VERIFY_EMAIL_OTP_ERROR_INVALID_BUSINESS_VALUE = 4;
    public static final int WIRE_VERIFY_EMAIL_OTP_ERROR_INVALID_OTP_VALUE = 1;
    public static final int WIRE_VERIFY_EMAIL_OTP_ERROR_OTP_EXPIRED_VALUE = 2;
    public static final int WIRE_VERIFY_EMAIL_OTP_ERROR_UNKNOWN_VALUE = 0;
    private static final com.google.protobuf.t0 internalValueMap = new com.google.protobuf.t0() { // from class: com.yygg.note.app.api.dto.proto.j1.a
        public j1 findValueByNumber(int i11) {
            return j1.forNumber(i11);
        }
    };
    private final int value;

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class b implements com.google.protobuf.u0 {
        static final com.google.protobuf.u0 INSTANCE = new b();

        private b() {
        }

        @Override // com.google.protobuf.u0
        public boolean isInRange(int i11) {
            return j1.forNumber(i11) != null;
        }
    }

    j1(int i11) {
        this.value = i11;
    }

    public static j1 forNumber(int i11) {
        if (i11 == 0) {
            return WIRE_VERIFY_EMAIL_OTP_ERROR_UNKNOWN;
        }
        if (i11 == 1) {
            return WIRE_VERIFY_EMAIL_OTP_ERROR_INVALID_OTP;
        }
        if (i11 == 2) {
            return WIRE_VERIFY_EMAIL_OTP_ERROR_OTP_EXPIRED;
        }
        if (i11 == 3) {
            return WIRE_VERIFY_EMAIL_OTP_ERROR_BUSINESS_NO_QUOTA;
        }
        if (i11 == 4) {
            return WIRE_VERIFY_EMAIL_OTP_ERROR_INVALID_BUSINESS;
        }
        if (i11 != 5) {
            return null;
        }
        return WIRE_VERIFY_EMAIL_OTP_ERROR_FORBIDDEN_BY_BUSINESS_POLICY;
    }

    public static com.google.protobuf.t0 internalGetValueMap() {
        return internalValueMap;
    }

    public static com.google.protobuf.u0 internalGetVerifier() {
        return b.INSTANCE;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static j1 valueOf(int i11) {
        return forNumber(i11);
    }
}
