package in;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum a implements s0 {
    SHARE_DIAGNOSTICS_STAGE_UNKNOWN(0),
    SHARE_DIAGNOSTICS_STAGE_CONFIRMATION_PENDING(1),
    SHARE_DIAGNOSTICS_STAGE_COLLECTING(2),
    SHARE_DIAGNOSTICS_STAGE_PROCESSING(3),
    SHARE_DIAGNOSTICS_STAGE_UPLOADING(4),
    SHARE_DIAGNOSTICS_STAGE_SUCCESS(5),
    SHARE_DIAGNOSTICS_STAGE_ERROR(6),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23485b;

    a(int i11) {
        this.f23485b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f23485b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
