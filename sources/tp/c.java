package tp;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum c implements s0 {
    STATE_UNKNOWN(0),
    STATE_LOADING(1),
    STATE_IDLE(2),
    STATE_EXPORTING(3),
    STATE_ZIPPING(4),
    STATE_EXPORT_SUCCESS(5),
    STATE_ERROR(6),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40493b;

    c(int i11) {
        this.f40493b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f40493b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
