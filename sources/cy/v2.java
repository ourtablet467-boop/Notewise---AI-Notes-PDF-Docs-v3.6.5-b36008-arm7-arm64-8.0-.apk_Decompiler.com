package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum v2 implements com.google.protobuf.s0 {
    STYLUS_TAIL_ACTION_UNKNOWN(0),
    STYLUS_TAIL_ACTION_ERASER(1),
    STYLUS_TAIL_ACTION_POINTER(2),
    f16195f(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16197b;

    v2(int i11) {
        this.f16197b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != f16195f) {
            return this.f16197b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
