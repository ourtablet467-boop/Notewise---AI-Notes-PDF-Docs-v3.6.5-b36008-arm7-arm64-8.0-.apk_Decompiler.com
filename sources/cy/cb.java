package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum cb implements com.google.protobuf.s0 {
    PLAYBACK_SPEED_UNKNOWN(0),
    PLAYBACK_SPEED_ZERO_FIVE(1),
    PLAYBACK_SPEED_ZERO_SEVEN_FIVE(2),
    PLAYBACK_SPEED_ONE(3),
    PLAYBACK_SPEED_ONE_TWO_FIVE(4),
    PLAYBACK_SPEED_ONE_FIVE(5),
    PLAYBACK_SPEED_TWO(6),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15845b;

    cb(int i11) {
        this.f15845b = i11;
    }

    public static cb a(int i11) {
        switch (i11) {
            case 0:
                return PLAYBACK_SPEED_UNKNOWN;
            case 1:
                return PLAYBACK_SPEED_ZERO_FIVE;
            case 2:
                return PLAYBACK_SPEED_ZERO_SEVEN_FIVE;
            case 3:
                return PLAYBACK_SPEED_ONE;
            case 4:
                return PLAYBACK_SPEED_ONE_TWO_FIVE;
            case 5:
                return PLAYBACK_SPEED_ONE_FIVE;
            case 6:
                return PLAYBACK_SPEED_TWO;
            default:
                return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15845b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
