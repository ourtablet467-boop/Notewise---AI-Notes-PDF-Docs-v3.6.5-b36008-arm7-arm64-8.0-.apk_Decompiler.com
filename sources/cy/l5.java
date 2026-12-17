package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum l5 implements com.google.protobuf.s0 {
    PDF_SOURCE_UNKNOWN(0),
    PDF_SOURCE_DEFAULT(1),
    PDF_SOURCE_IMAGES(2),
    PDF_SOURCE_SCAN(3),
    PDF_SOURCE_ZIP(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16029b;

    l5(int i11) {
        this.f16029b = i11;
    }

    public static l5 a(int i11) {
        if (i11 == 0) {
            return PDF_SOURCE_UNKNOWN;
        }
        if (i11 == 1) {
            return PDF_SOURCE_DEFAULT;
        }
        if (i11 == 2) {
            return PDF_SOURCE_IMAGES;
        }
        if (i11 == 3) {
            return PDF_SOURCE_SCAN;
        }
        if (i11 != 4) {
            return null;
        }
        return PDF_SOURCE_ZIP;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16029b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
