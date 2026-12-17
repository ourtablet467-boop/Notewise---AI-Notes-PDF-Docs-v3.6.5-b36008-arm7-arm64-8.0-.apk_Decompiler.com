package dx;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum m implements com.google.protobuf.s0 {
    CLOUD_STORAGE_TIER_UNKNOWN(0),
    CLOUD_STORAGE_TIER_1GB(1),
    CLOUD_STORAGE_TIER_10GB(2),
    CLOUD_STORAGE_TIER_100GB(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17293b;

    m(int i11) {
        this.f17293b = i11;
    }

    public static m a(int i11) {
        if (i11 == 0) {
            return CLOUD_STORAGE_TIER_UNKNOWN;
        }
        if (i11 == 1) {
            return CLOUD_STORAGE_TIER_1GB;
        }
        if (i11 == 2) {
            return CLOUD_STORAGE_TIER_10GB;
        }
        if (i11 != 3) {
            return null;
        }
        return CLOUD_STORAGE_TIER_100GB;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f17293b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
