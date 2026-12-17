package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum ha implements com.google.protobuf.s0 {
    MK_TEMPLATE_SORT_BY_UNKNOWN(0),
    MK_TEMPLATE_SORT_BY_RECOMMENDED(1),
    MK_TEMPLATE_SORT_BY_LAST_UPDATED_TIMESTAMP(2),
    MK_TEMPLATE_SORT_BY_PRICE(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15948b;

    ha(int i11) {
        this.f15948b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15948b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
