package on;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum a implements s0 {
    ACTIVATE_UNLIMITED_ERROR_UNKNOWN(0),
    ACTIVATE_UNLIMITED_ERROR_INVALID_LICENSE(1),
    ACTIVATE_UNLIMITED_ERROR_LICENSE_EXHAUSTED(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33402b;

    a(int i11) {
        this.f33402b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f33402b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
