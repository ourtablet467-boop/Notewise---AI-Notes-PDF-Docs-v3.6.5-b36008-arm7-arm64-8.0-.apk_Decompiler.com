package yt;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum v implements s0 {
    SHAPE_EDIT_MODE_TYPE_UNRECOGNIZED(0),
    SHAPE_EDIT_MODE_TYPE_NORMAL(1),
    SHAPE_EDIT_MODE_TYPE_REMOVING_CONTROL_POINTS(2),
    SHAPE_EDIT_MODE_TYPE_SHOWING_CONSTRAINT_ONLY(3),
    SHAPE_EDIT_MODE_TYPE_UPDATING_CORNER_RADIUS_PER_VERTEX(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47091b;

    v(int i11) {
        this.f47091b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f47091b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
