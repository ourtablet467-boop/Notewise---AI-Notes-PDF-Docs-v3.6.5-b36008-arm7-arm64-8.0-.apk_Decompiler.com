package ym;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum b implements s0 {
    ADD_PAGE_SOURCE_UNKNOWN(0),
    ADD_PAGE_SOURCE_APP_BAR(1),
    ADD_PAGE_SOURCE_OVERVIEW(2),
    ADD_PAGE_SOURCE_END_SHORTCUT(3),
    /* JADX INFO: Fake field, exist only in values array */
    ADD_PAGE_SOURCE_OVERSCROLL_BUTTON(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46407b;

    b(int i11) {
        this.f46407b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f46407b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
