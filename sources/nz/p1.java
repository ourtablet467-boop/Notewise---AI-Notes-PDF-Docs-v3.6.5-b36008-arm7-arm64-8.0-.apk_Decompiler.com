package nz;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum p1 implements com.google.protobuf.s0 {
    UI_THEME_UNKNOWN(0),
    UI_THEME_LIGHT(1),
    UI_THEME_DARK(2),
    UI_THEME_FOLLOW_SYSTEM(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31096b;

    p1(int i11) {
        this.f31096b = i11;
    }

    public static p1 a(int i11) {
        if (i11 == 0) {
            return UI_THEME_UNKNOWN;
        }
        if (i11 == 1) {
            return UI_THEME_LIGHT;
        }
        if (i11 == 2) {
            return UI_THEME_DARK;
        }
        if (i11 != 3) {
            return null;
        }
        return UI_THEME_FOLLOW_SYSTEM;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f31096b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
