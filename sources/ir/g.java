package ir;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum g implements s0 {
    PLAYBACK_STATE_UNKNOWN(0),
    PLAYBACK_STATE_IDLE(1),
    PLAYBACK_STATE_PREPARING(2),
    PLAYBACK_STATE_PLAYING(3),
    PLAYBACK_STATE_PAUSED(4),
    PLAYBACK_STATE_STOPPED(5),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24077b;

    g(int i11) {
        this.f24077b = i11;
    }

    public static g a(int i11) {
        if (i11 == 0) {
            return PLAYBACK_STATE_UNKNOWN;
        }
        if (i11 == 1) {
            return PLAYBACK_STATE_IDLE;
        }
        if (i11 == 2) {
            return PLAYBACK_STATE_PREPARING;
        }
        if (i11 == 3) {
            return PLAYBACK_STATE_PLAYING;
        }
        if (i11 == 4) {
            return PLAYBACK_STATE_PAUSED;
        }
        if (i11 != 5) {
            return null;
        }
        return PLAYBACK_STATE_STOPPED;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f24077b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
