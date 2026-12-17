package ym;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum o implements s0 {
    RESULT_TYPE_UNKNOWN(0),
    RESULT_TYPE_OPEN_STORE(1),
    RESULT_TYPE_NEGATIVE(2),
    RESULT_TYPE_CANCELLED(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46437b;

    o(int i11) {
        this.f46437b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f46437b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
