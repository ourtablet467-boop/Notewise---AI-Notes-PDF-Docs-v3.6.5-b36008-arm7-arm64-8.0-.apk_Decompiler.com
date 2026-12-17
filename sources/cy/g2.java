package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum g2 implements com.google.protobuf.s0 {
    HOME_VIEW_MODE_UNSPECIFIED(0),
    HOME_VIEW_MODE_LIST(1),
    HOME_VIEW_MODE_GRID(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15922b;

    g2(int i11) {
        this.f15922b = i11;
    }

    public static g2 a(int i11) {
        if (i11 == 0) {
            return HOME_VIEW_MODE_UNSPECIFIED;
        }
        if (i11 == 1) {
            return HOME_VIEW_MODE_LIST;
        }
        if (i11 != 2) {
            return null;
        }
        return HOME_VIEW_MODE_GRID;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15922b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
