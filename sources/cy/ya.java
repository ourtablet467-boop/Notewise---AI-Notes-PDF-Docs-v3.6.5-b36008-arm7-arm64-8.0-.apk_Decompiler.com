package cy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum ya implements com.google.protobuf.s0 {
    NEW_NOTE_NAME_FORMAT_UNKNOWN(0),
    NEW_NOTE_NAME_FORMAT_PLAIN(1),
    NEW_NOTE_NAME_FORMAT_DATE_YYYY_MM_DD(2),
    NEW_NOTE_NAME_FORMAT_DATE_MM_DD_YYYY(3),
    NEW_NOTE_NAME_FORMAT_DATE_DD_MM_YYYY(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16284b;

    ya(int i11) {
        this.f16284b = i11;
    }

    public static ya a(int i11) {
        if (i11 == 0) {
            return NEW_NOTE_NAME_FORMAT_UNKNOWN;
        }
        if (i11 == 1) {
            return NEW_NOTE_NAME_FORMAT_PLAIN;
        }
        if (i11 == 2) {
            return NEW_NOTE_NAME_FORMAT_DATE_YYYY_MM_DD;
        }
        if (i11 == 3) {
            return NEW_NOTE_NAME_FORMAT_DATE_MM_DD_YYYY;
        }
        if (i11 != 4) {
            return null;
        }
        return NEW_NOTE_NAME_FORMAT_DATE_DD_MM_YYYY;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f16284b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
