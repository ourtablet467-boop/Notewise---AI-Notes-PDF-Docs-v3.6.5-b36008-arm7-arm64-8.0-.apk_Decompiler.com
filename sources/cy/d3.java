package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum d3 implements com.google.protobuf.s0 {
    MK_CONTENT_PRICE_TIER_UNKNOWN(0),
    MK_CONTENT_PRICE_TIER_1(1),
    MK_CONTENT_PRICE_TIER_2(2),
    MK_CONTENT_PRICE_TIER_3(3),
    MK_CONTENT_PRICE_TIER_4(4),
    MK_CONTENT_PRICE_TIER_5(5),
    MK_CONTENT_PRICE_TIER_6(6),
    MK_CONTENT_PRICE_TIER_7(7),
    MK_CONTENT_PRICE_TIER_8(8),
    MK_CONTENT_PRICE_TIER_9(9),
    MK_CONTENT_PRICE_TIER_10(10),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15863b;

    d3(int i11) {
        this.f15863b = i11;
    }

    public static d3 a(int i11) {
        switch (i11) {
            case 0:
                return MK_CONTENT_PRICE_TIER_UNKNOWN;
            case 1:
                return MK_CONTENT_PRICE_TIER_1;
            case 2:
                return MK_CONTENT_PRICE_TIER_2;
            case 3:
                return MK_CONTENT_PRICE_TIER_3;
            case 4:
                return MK_CONTENT_PRICE_TIER_4;
            case 5:
                return MK_CONTENT_PRICE_TIER_5;
            case 6:
                return MK_CONTENT_PRICE_TIER_6;
            case 7:
                return MK_CONTENT_PRICE_TIER_7;
            case 8:
                return MK_CONTENT_PRICE_TIER_8;
            case 9:
                return MK_CONTENT_PRICE_TIER_9;
            case 10:
                return MK_CONTENT_PRICE_TIER_10;
            default:
                return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15863b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
