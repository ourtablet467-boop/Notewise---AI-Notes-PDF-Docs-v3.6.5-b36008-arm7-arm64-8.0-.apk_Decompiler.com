package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum t4 implements com.google.protobuf.s0 {
    PAGE_SIZE_TYPE_UNKNOWN(0),
    PAGE_SIZE_TYPE_A4(1),
    PAGE_SIZE_TYPE_A5(2),
    PAGE_SIZE_TYPE_A6(3),
    PAGE_SIZE_TYPE_A7(4),
    PAGE_SIZE_TYPE_A3(7),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16164b;

    t4(int i11) {
        this.f16164b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16164b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
