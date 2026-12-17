package vw;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum d implements s0 {
    RESET_PASSWORD_STATE_UNKNOWN(0),
    RESET_PASSWORD_STATE_PROCESSING(1),
    RESET_PASSWORD_STATE_SUCCEED(2),
    RESET_PASSWORD_STATE_FAILED(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f43607b;

    d(int i11) {
        this.f43607b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f43607b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
