package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum ja implements com.google.protobuf.s0 {
    SORT_ORDER_UNSPECIFIED(0),
    SORT_ORDER_ASC(1),
    SORT_ORDER_DESC(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16015b;

    ja(int i11) {
        this.f16015b = i11;
    }

    public static ja a(int i11) {
        if (i11 == 0) {
            return SORT_ORDER_UNSPECIFIED;
        }
        if (i11 == 1) {
            return SORT_ORDER_ASC;
        }
        if (i11 != 2) {
            return null;
        }
        return SORT_ORDER_DESC;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16015b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
