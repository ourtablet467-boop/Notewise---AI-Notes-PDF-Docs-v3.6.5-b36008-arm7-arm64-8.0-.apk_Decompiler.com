package px;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum d implements s0 {
    QUEUE_ITEM_STATE_UNKNOWN(0),
    QUEUE_ITEM_STATE_PENDING(1),
    QUEUE_ITEM_STATE_IN_PROGRESS(2),
    QUEUE_ITEM_STATE_COMPLETED(3),
    QUEUE_ITEM_STATE_ERROR(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36009b;

    d(int i11) {
        this.f36009b = i11;
    }

    public static d a(int i11) {
        if (i11 == 0) {
            return QUEUE_ITEM_STATE_UNKNOWN;
        }
        if (i11 == 1) {
            return QUEUE_ITEM_STATE_PENDING;
        }
        if (i11 == 2) {
            return QUEUE_ITEM_STATE_IN_PROGRESS;
        }
        if (i11 == 3) {
            return QUEUE_ITEM_STATE_COMPLETED;
        }
        if (i11 != 4) {
            return null;
        }
        return QUEUE_ITEM_STATE_ERROR;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f36009b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
