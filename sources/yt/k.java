package yt;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum k implements s0 {
    /* JADX INFO: Fake field, exist only in values array */
    SELECTION_MODE_UNRECOGNIZED(0),
    /* JADX INFO: Fake field, exist only in values array */
    SELECTION_MODE_IDLE(1),
    SELECTION_MODE_NORMAL(2),
    SELECTION_MODE_IMAGE_CROP(3),
    SELECTION_MODE_SHAPE_EDIT(4),
    SELECTION_MODE_TEXT_EDIT(5),
    SELECTION_MODE_TABLE_EDIT(6),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47067b;

    k(int i11) {
        this.f47067b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f47067b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
