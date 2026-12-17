package uo;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum c implements s0 {
    FEATURE_SETUP_STEP_UNSPECIFIED(0),
    FEATURE_SETUP_STEP_OCR(1),
    FEATURE_SETUP_STEP_AUDIO_TRANSCRIPTION(2),
    FEATURE_SETUP_STEP_SUCCESS(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f41424b;

    c(int i11) {
        this.f41424b = i11;
    }

    public static c a(int i11) {
        if (i11 == 0) {
            return FEATURE_SETUP_STEP_UNSPECIFIED;
        }
        if (i11 == 1) {
            return FEATURE_SETUP_STEP_OCR;
        }
        if (i11 == 2) {
            return FEATURE_SETUP_STEP_AUDIO_TRANSCRIPTION;
        }
        if (i11 != 3) {
            return null;
        }
        return FEATURE_SETUP_STEP_SUCCESS;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f41424b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
