package po;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum g implements s0 {
    FEATURE_INTRO_TYPE_UNKNOWN(0),
    FEATURE_INTRO_TYPE_FINGER_MODE(1),
    FEATURE_INTRO_TYPE_RULER(2),
    FEATURE_INTRO_TYPE_LASSO_LOCK(3),
    FEATURE_INTRO_TYPE_OCR(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35496b;

    g(int i11) {
        this.f35496b = i11;
    }

    public static g a(int i11) {
        if (i11 == 0) {
            return FEATURE_INTRO_TYPE_UNKNOWN;
        }
        if (i11 == 1) {
            return FEATURE_INTRO_TYPE_FINGER_MODE;
        }
        if (i11 == 2) {
            return FEATURE_INTRO_TYPE_RULER;
        }
        if (i11 == 3) {
            return FEATURE_INTRO_TYPE_LASSO_LOCK;
        }
        if (i11 != 4) {
            return null;
        }
        return FEATURE_INTRO_TYPE_OCR;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f35496b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
