package az;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum f implements s0 {
    NOT_MOVE_REASON_UNKNOWN(0),
    NOT_MOVE_REASON_NO_CONTENT(1),
    NOT_MOVE_REASON_TOO_LARGE(2),
    NOT_MOVE_REASON_ACKNOWLEDGED_TO_IGNORE(3),
    NOT_MOVE_REASON_SKIPPED_BY_USER(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1919b;

    f(int i11) {
        this.f1919b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f1919b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
