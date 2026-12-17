package xo;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum x implements s0 {
    NOTEWISE_FORMAT_IMPORT_ACCESS_AWARE_CONTENT_TYPE_UNKNOWN(0),
    NOTEWISE_FORMAT_IMPORT_ACCESS_AWARE_CONTENT_TYPE_VIDEO(1),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f45313b;

    x(int i11) {
        this.f45313b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f45313b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
