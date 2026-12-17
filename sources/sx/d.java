package sx;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum d implements s0 {
    f39439c(0),
    STATE_FETCHING(1),
    STATE_FETCHED(2),
    STATE_FETCH_ERROR(3),
    STATE_USER_NOT_SIGNED_IN(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39446b;

    d(int i11) {
        this.f39446b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f39446b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
