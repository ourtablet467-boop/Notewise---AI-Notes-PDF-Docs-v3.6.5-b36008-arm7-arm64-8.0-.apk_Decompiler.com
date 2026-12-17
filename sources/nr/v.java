package nr;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum v implements com.google.protobuf.s0 {
    NOTE_FLOATING_UI_LAYOUT_TYPE_UNKNOWN(0),
    NOTE_FLOATING_UI_LAYOUT_TYPE_EXPANDED(1),
    NOTE_FLOATING_UI_LAYOUT_TYPE_MEDIUM(2),
    NOTE_FLOATING_UI_LAYOUT_TYPE_COMPACT(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30918b;

    v(int i11) {
        this.f30918b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f30918b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
