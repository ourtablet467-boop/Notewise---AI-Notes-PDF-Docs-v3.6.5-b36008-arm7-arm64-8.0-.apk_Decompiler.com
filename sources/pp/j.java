package pp;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum j implements s0 {
    HOME_TAB_UNKNOWN(0),
    HOME_TAB_HOME(1),
    HOME_TAB_SHARED(2),
    HOME_TAB_MARKETPLACE(3),
    HOME_TAB_RECYCLE_BIN(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35515b;

    j(int i11) {
        this.f35515b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f35515b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
