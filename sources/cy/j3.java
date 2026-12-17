package cy;

import com.onesignal.user.internal.operations.impl.executors.jQz.pXMeoIIoiRI;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum j3 implements com.google.protobuf.s0 {
    MK_TEMPLATE_COLOR_UNKNOWN(0),
    MK_TEMPLATE_COLOR_WHITE(1),
    MK_TEMPLATE_COLOR_BLACK(2),
    MK_TEMPLATE_COLOR_GRAY(3),
    MK_TEMPLATE_COLOR_RED(4),
    MK_TEMPLATE_COLOR_PINK(5),
    MK_TEMPLATE_COLOR_ORANGE(6),
    MK_TEMPLATE_COLOR_YELLOW(7),
    MK_TEMPLATE_COLOR_GREEN(8),
    MK_TEMPLATE_COLOR_BLUE(9),
    MK_TEMPLATE_COLOR_NEUTRAL(10),
    MK_TEMPLATE_COLOR_MULTIPLE(11),
    MK_TEMPLATE_COLOR_PURPLE(12),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15981b;

    j3(int i11) {
        this.f15981b = i11;
    }

    public static j3 a(int i11) {
        switch (i11) {
            case 0:
                return MK_TEMPLATE_COLOR_UNKNOWN;
            case 1:
                return MK_TEMPLATE_COLOR_WHITE;
            case 2:
                return MK_TEMPLATE_COLOR_BLACK;
            case 3:
                return MK_TEMPLATE_COLOR_GRAY;
            case 4:
                return MK_TEMPLATE_COLOR_RED;
            case 5:
                return MK_TEMPLATE_COLOR_PINK;
            case 6:
                return MK_TEMPLATE_COLOR_ORANGE;
            case 7:
                return MK_TEMPLATE_COLOR_YELLOW;
            case 8:
                return MK_TEMPLATE_COLOR_GREEN;
            case 9:
                return MK_TEMPLATE_COLOR_BLUE;
            case 10:
                return MK_TEMPLATE_COLOR_NEUTRAL;
            case 11:
                return MK_TEMPLATE_COLOR_MULTIPLE;
            case 12:
                return MK_TEMPLATE_COLOR_PURPLE;
            default:
                return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f15981b;
        }
        throw new IllegalArgumentException(pXMeoIIoiRI.dAEfNRpZtmblCpG);
    }
}
