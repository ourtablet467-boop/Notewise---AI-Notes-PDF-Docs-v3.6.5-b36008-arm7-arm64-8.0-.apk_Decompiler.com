package ax;

import com.yygg.note.app.api.dto.proto.j1;
import com.yygg.note.app.api.dto.proto.q0;
import dx.g0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f1767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f1768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f1769c;

    static {
        int[] iArr = new int[g0.values().length];
        f1769c = iArr;
        try {
            iArr[1] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f1769c[2] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f1769c[0] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f1769c[3] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr2 = new int[j1.values().length];
        f1768b = iArr2;
        try {
            iArr2[j1.WIRE_VERIFY_EMAIL_OTP_ERROR_INVALID_OTP.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f1768b[j1.WIRE_VERIFY_EMAIL_OTP_ERROR_OTP_EXPIRED.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f1768b[j1.WIRE_VERIFY_EMAIL_OTP_ERROR_BUSINESS_NO_QUOTA.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f1768b[j1.WIRE_VERIFY_EMAIL_OTP_ERROR_INVALID_BUSINESS.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f1768b[j1.WIRE_VERIFY_EMAIL_OTP_ERROR_FORBIDDEN_BY_BUSINESS_POLICY.ordinal()] = 5;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f1768b[j1.WIRE_VERIFY_EMAIL_OTP_ERROR_UNKNOWN.ordinal()] = 6;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f1768b[j1.UNRECOGNIZED.ordinal()] = 7;
        } catch (NoSuchFieldError unused11) {
        }
        int[] iArr3 = new int[q0.values().length];
        f1767a = iArr3;
        try {
            iArr3[q0.WIRE_REQUEST_EMAIL_OTP_ERROR_INVALID_EMAIL.ordinal()] = 1;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            f1767a[q0.WIRE_REQUEST_EMAIL_OTP_ERROR_TOO_MANY_REQUEST.ordinal()] = 2;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            f1767a[q0.WIRE_REQUEST_EMAIL_OTP_ERROR_UNSUPPORTED_EMAIL_DOMAIN.ordinal()] = 3;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            f1767a[q0.WIRE_REQUEST_EMAIL_OTP_ERROR_UNKNOWN.ordinal()] = 4;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            f1767a[q0.UNRECOGNIZED.ordinal()] = 5;
        } catch (NoSuchFieldError unused16) {
        }
    }
}
