package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum la implements com.google.protobuf.s0 {
    f16030c(0),
    TEMPLATE_SORT_BY_NAME(1),
    TEMPLATE_SORT_BY_CREATION_TIME(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16035b;

    la(int i11) {
        this.f16035b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16035b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
