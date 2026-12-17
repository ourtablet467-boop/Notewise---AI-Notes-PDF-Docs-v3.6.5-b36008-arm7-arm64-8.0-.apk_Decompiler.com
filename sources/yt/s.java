package yt;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum s implements s0 {
    NORMAL_MODE_OPERATION_UNRECOGNIZED(0),
    NORMAL_MODE_OPERATION_STOPPED(1),
    NORMAL_MODE_OPERATION_MOVING(2),
    NORMAL_MODE_OPERATION_RESIZING(3),
    NORMAL_MODE_OPERATION_ROTATING(4),
    NORMAL_MODE_OPERATION_SELECTION_TOOL_UPDATING(5),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47083b;

    s(int i11) {
        this.f47083b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f47083b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
