package uo;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum g implements s0 {
    /* JADX INFO: Fake field, exist only in values array */
    OCR_STATE_UNSPECIFIED(0),
    OCR_STATE_IDLE(1),
    /* JADX INFO: Fake field, exist only in values array */
    OCR_STATE_PROCESSING(2),
    /* JADX INFO: Fake field, exist only in values array */
    OCR_STATE_DONE(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f41445b;

    g(int i11) {
        this.f41445b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f41445b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
