package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum xa implements com.google.protobuf.s0 {
    ADD_NEW_PAGE_TYPE_UNKNOWN(0),
    BEFORE_CURRENT_PAGE(1),
    AFTER_CURRENT_PAGE(2),
    NOTE_START(3),
    NOTE_END(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16264b;

    xa(int i11) {
        this.f16264b = i11;
    }

    public static xa a(int i11) {
        if (i11 == 0) {
            return ADD_NEW_PAGE_TYPE_UNKNOWN;
        }
        if (i11 == 1) {
            return BEFORE_CURRENT_PAGE;
        }
        if (i11 == 2) {
            return AFTER_CURRENT_PAGE;
        }
        if (i11 == 3) {
            return NOTE_START;
        }
        if (i11 != 4) {
            return null;
        }
        return NOTE_END;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16264b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
