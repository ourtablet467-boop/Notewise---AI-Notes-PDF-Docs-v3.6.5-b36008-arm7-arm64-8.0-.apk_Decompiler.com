package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum ea implements com.google.protobuf.s0 {
    HOME_SORT_BY_UNSPECIFIED(0),
    HOME_SORT_BY_NAME(1),
    HOME_SORT_BY_LAST_MODIFIED_TIME(2),
    HOME_SORT_BY_CREATION_TIME(3),
    HOME_SORT_BY_SHARE_DATE(4),
    HOME_SORT_BY_LAST_OPEN_TIME(5),
    HOME_SORT_BY_REMAINING_TIME_TO_DELETION(6),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15891b;

    ea(int i11) {
        this.f15891b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15891b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
