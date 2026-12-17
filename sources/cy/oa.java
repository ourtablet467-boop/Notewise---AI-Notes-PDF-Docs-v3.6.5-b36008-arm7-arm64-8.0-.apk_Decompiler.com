package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum oa implements com.google.protobuf.s0 {
    HA_UNKNOWN(0),
    HA_LEFT(1),
    HA_CENTER(2),
    HA_RIGHT(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16097b;

    oa(int i11) {
        this.f16097b = i11;
    }

    public static oa a(int i11) {
        if (i11 == 0) {
            return HA_UNKNOWN;
        }
        if (i11 == 1) {
            return HA_LEFT;
        }
        if (i11 == 2) {
            return HA_CENTER;
        }
        if (i11 != 3) {
            return null;
        }
        return HA_RIGHT;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16097b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
