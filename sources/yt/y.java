package yt;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum y implements s0 {
    TABLE_EDIT_MODE_OPERATION_UNRECOGNIZED(0),
    TABLE_EDIT_MODE_OPERATION_STOPPED(1),
    TABLE_EDIT_MODE_OPERATION_MOVING(2),
    TABLE_EDIT_MODE_OPERATION_RESIZING(3),
    TABLE_EDIT_MODE_OPERATION_SWIPING(4),
    TABLE_EDIT_MODE_OPERATION_EXPANDING(5),
    TABLE_EDIT_MODE_OPERATION_SELECTION_TOOL_UPDATING(6),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47100b;

    y(int i11) {
        this.f47100b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f47100b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
