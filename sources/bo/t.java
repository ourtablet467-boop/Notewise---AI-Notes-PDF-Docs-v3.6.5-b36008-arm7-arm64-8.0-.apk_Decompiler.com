package bo;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum t implements s0 {
    REFERRAL_STATUS_UNKNOWN(0),
    REFERRAL_STATUS_REDEEMED(1),
    REFERRAL_STATUS_STORAGE_EARNED(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3319b;

    t(int i11) {
        this.f3319b = i11;
    }

    public static t a(int i11) {
        if (i11 == 0) {
            return REFERRAL_STATUS_UNKNOWN;
        }
        if (i11 == 1) {
            return REFERRAL_STATUS_REDEEMED;
        }
        if (i11 != 2) {
            return null;
        }
        return REFERRAL_STATUS_STORAGE_EARNED;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f3319b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
