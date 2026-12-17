package cn;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum b implements s0 {
    /* JADX INFO: Fake field, exist only in values array */
    CURRENT_PAGE_UNKNOWN(0),
    CURRENT_PAGE_ROOT(1),
    /* JADX INFO: Fake field, exist only in values array */
    CURRENT_PAGE_TOOLBOX(2),
    /* JADX INFO: Fake field, exist only in values array */
    CURRENT_PAGE_LINK(3),
    /* JADX INFO: Fake field, exist only in values array */
    CURRENT_PAGE_PASSWORD(4),
    /* JADX INFO: Fake field, exist only in values array */
    CURRENT_PAGE_SNAP_TO_ALIGN(5),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4289b;

    b(int i11) {
        this.f4289b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f4289b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
