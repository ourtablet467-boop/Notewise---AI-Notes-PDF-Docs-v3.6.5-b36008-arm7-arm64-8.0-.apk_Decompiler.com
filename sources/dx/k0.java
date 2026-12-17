package dx;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum k0 implements com.google.protobuf.s0 {
    PLAN_UNKNOWN(0),
    PLAN_FREE(1),
    PLAN_UNLIMITED(2),
    PLAN_CLOUD(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17286b;

    k0(int i11) {
        this.f17286b = i11;
    }

    public static k0 a(int i11) {
        if (i11 == 0) {
            return PLAN_UNKNOWN;
        }
        if (i11 == 1) {
            return PLAN_FREE;
        }
        if (i11 == 2) {
            return PLAN_UNLIMITED;
        }
        if (i11 != 3) {
            return null;
        }
        return PLAN_CLOUD;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f17286b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
