package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum a implements com.google.protobuf.s0 {
    COLLABORATOR_ACCESS_TYPE_UNKNOWN(0),
    COLLABORATOR_ACCESS_TYPE_EDITOR(1),
    COLLABORATOR_ACCESS_TYPE_VIEWER(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15723b;

    a(int i11) {
        this.f15723b = i11;
    }

    public static a a(int i11) {
        if (i11 == 0) {
            return COLLABORATOR_ACCESS_TYPE_UNKNOWN;
        }
        if (i11 == 1) {
            return COLLABORATOR_ACCESS_TYPE_EDITOR;
        }
        if (i11 != 2) {
            return null;
        }
        return COLLABORATOR_ACCESS_TYPE_VIEWER;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15723b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
