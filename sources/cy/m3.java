package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum m3 implements com.google.protobuf.s0 {
    GOOGLE_CONNECTION_STATUS_UNKNOWN(0),
    GOOGLE_CONNECTION_STATUS_NO_INTERNET(1),
    GOOGLE_CONNECTION_STATUS_HAS_GOOGLE_CONNECTION(2),
    GOOGLE_CONNECTION_STATUS_NO_GOOGLE_CONNECTION(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16042b;

    m3(int i11) {
        this.f16042b = i11;
    }

    public static m3 a(int i11) {
        if (i11 == 0) {
            return GOOGLE_CONNECTION_STATUS_UNKNOWN;
        }
        if (i11 == 1) {
            return GOOGLE_CONNECTION_STATUS_NO_INTERNET;
        }
        if (i11 == 2) {
            return GOOGLE_CONNECTION_STATUS_HAS_GOOGLE_CONNECTION;
        }
        if (i11 != 3) {
            return null;
        }
        return GOOGLE_CONNECTION_STATUS_NO_GOOGLE_CONNECTION;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16042b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
