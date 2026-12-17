package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum r implements com.google.protobuf.s0 {
    AUDIO_TRANSCRIPTION_STATUS_UNKNOWN(0),
    AUDIO_TRANSCRIPTION_STATUS_PROCESSING(1),
    AUDIO_TRANSCRIPTION_STATUS_COMPLETE(2),
    AUDIO_TRANSCRIPTION_STATUS_FAILED(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16118b;

    r(int i11) {
        this.f16118b = i11;
    }

    public static r a(int i11) {
        if (i11 == 0) {
            return AUDIO_TRANSCRIPTION_STATUS_UNKNOWN;
        }
        if (i11 == 1) {
            return AUDIO_TRANSCRIPTION_STATUS_PROCESSING;
        }
        if (i11 == 2) {
            return AUDIO_TRANSCRIPTION_STATUS_COMPLETE;
        }
        if (i11 != 3) {
            return null;
        }
        return AUDIO_TRANSCRIPTION_STATUS_FAILED;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16118b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
