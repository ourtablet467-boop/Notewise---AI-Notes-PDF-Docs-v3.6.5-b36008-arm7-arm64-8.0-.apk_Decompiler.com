package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum n1 implements com.google.protobuf.s0 {
    FILE_TYPE_UNKNOWN(0),
    FILE_TYPE_PDF(1),
    FILE_TYPE_IMAGE(2),
    FILE_TYPE_ZIP_OR_NOTEWISE(3),
    FILE_TYPE_ZIP(4),
    FILE_TYPE_NOTEWISE(5),
    FILE_TYPE_MORE_FORMATS(6),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16051b;

    n1(int i11) {
        this.f16051b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16051b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
