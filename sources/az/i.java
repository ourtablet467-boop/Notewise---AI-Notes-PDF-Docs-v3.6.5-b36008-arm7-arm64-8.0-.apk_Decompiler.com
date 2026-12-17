package az;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum i implements s0 {
    STATE_UNKNOWN(0),
    STATE_NOT_STARTED(1),
    STATE_IN_PROGRESS(2),
    STATE_COMPLETED(3),
    STATE_FAILED(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1927b;

    i(int i11) {
        this.f1927b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f1927b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
