package ov;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum b implements s0 {
    TEMPLATE_DISPLAY_TYPE_UNKNOWN(0),
    TEMPLATE_DISPLAY_TYPE_BUILT_IN(1),
    TEMPLATE_DISPLAY_TYPE_CUSTOM(2),
    TEMPLATE_DISPLAY_TYPE_TEMPLATE_DETAILS(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33593b;

    b(int i11) {
        this.f33593b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f33593b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
