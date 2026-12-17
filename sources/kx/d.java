package kx;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum d implements s0 {
    ACTIVATION_STATE_UNKNOWN(0),
    ACTIVATION_STATE_IDLE(1),
    ACTIVATION_STATE_PROCESSING(2),
    ACTIVATION_STATE_REQUIRES_UNLINK_EXISTING_DEVICE(3),
    ACTIVATION_STATE_ERROR(4),
    ACTIVATION_STATE_SUCCESS(5),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26802b;

    d(int i11) {
        this.f26802b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f26802b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
