package yt;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum z implements s0 {
    TABLE_EDIT_MODE_TARGET_UNRECOGNIZED(0),
    TABLE_EDIT_MODE_TARGET_TABLE(1),
    TABLE_EDIT_MODE_TARGET_ROW(2),
    TABLE_EDIT_MODE_TARGET_COLUMN(3),
    TABLE_EDIT_MODE_TARGET_CELL(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47108b;

    z(int i11) {
        this.f47108b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f47108b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
