package wx;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum n implements s0 {
    PURCHASE_SUCCESS_CONGRATS_TYPE_UNKNOWN(0),
    PURCHASE_SUCCESS_CONGRATS_TYPE_UNLIMITED(1),
    PURCHASE_SUCCESS_CONGRATS_TYPE_CLOUD(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f44760b;

    n(int i11) {
        this.f44760b = i11;
    }

    public static n a(int i11) {
        if (i11 == 0) {
            return PURCHASE_SUCCESS_CONGRATS_TYPE_UNKNOWN;
        }
        if (i11 == 1) {
            return PURCHASE_SUCCESS_CONGRATS_TYPE_UNLIMITED;
        }
        if (i11 != 2) {
            return null;
        }
        return PURCHASE_SUCCESS_CONGRATS_TYPE_CLOUD;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f44760b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
