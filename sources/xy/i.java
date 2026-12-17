package xy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum i implements com.google.protobuf.s0 {
    STORAGE_SHAPE_CALLOUT_TYPE_UNKNOWN(0),
    STORAGE_SHAPE_CALLOUT_TYPE_RECTANGLE(1),
    STORAGE_SHAPE_CALLOUT_TYPE_OVAL(2),
    STORAGE_SHAPE_CALLOUT_TYPE_CLOUD(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f45740b;

    i(int i11) {
        this.f45740b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f45740b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
