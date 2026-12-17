package xo;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum s implements s0 {
    IMPORT_STATE_UNKNOWN(0),
    IMPORT_STATE_WAITING(1),
    IMPORT_STATE_IN_PROGRESS(2),
    IMPORT_STATE_ERROR(3),
    IMPORT_STATE_COMPLETED(4),
    f45305h(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f45307b;

    s(int i11) {
        this.f45307b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != f45305h) {
            return this.f45307b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
