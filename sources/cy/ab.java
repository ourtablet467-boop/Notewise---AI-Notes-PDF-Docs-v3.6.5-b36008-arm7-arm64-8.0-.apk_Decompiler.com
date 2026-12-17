package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum ab implements com.google.protobuf.s0 {
    NOTE_OUTLINE_FILTER_UNKNOWN(0),
    NOTE_OUTLINE_FILTER_PDF_OUTLINE_ONLY(1),
    NOTE_OUTLINE_FILTER_CUSTOM_OUTLINE_ONLY(2),
    NOTE_OUTLINE_FILTER_ALL(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15765b;

    ab(int i11) {
        this.f15765b = i11;
    }

    public static ab a(int i11) {
        if (i11 == 0) {
            return NOTE_OUTLINE_FILTER_UNKNOWN;
        }
        if (i11 == 1) {
            return NOTE_OUTLINE_FILTER_PDF_OUTLINE_ONLY;
        }
        if (i11 == 2) {
            return NOTE_OUTLINE_FILTER_CUSTOM_OUTLINE_ONLY;
        }
        if (i11 != 3) {
            return null;
        }
        return NOTE_OUTLINE_FILTER_ALL;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15765b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
