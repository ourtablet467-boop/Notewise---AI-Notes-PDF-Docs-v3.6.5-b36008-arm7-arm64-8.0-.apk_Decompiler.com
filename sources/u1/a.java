package u1;

import fk.XuY.lBAtoRHGDs;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static int a(int i11, String minUiDefaultRotation) {
        String str;
        Intrinsics.checkNotNullParameter(minUiDefaultRotation, "minUiDefaultRotation");
        switch (minUiDefaultRotation) {
            case "ROTATION_RIGHT":
                str = "ORIENTATION_90";
                break;
            case "ROTATION_DOWN":
                str = "ORIENTATION_180";
                break;
            case "ROTATION_LEFT":
                str = "ORIENTATION_270";
                break;
            case "ROTATION_NONE":
                str = "ORIENTATION_0";
                break;
            default:
                return -1;
        }
        return b(i11, str);
    }

    public static int b(int i11, String orientation) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        switch (orientation.hashCode()) {
            case -1559565983:
                if (!orientation.equals("ORIENTATION_0")) {
                    return -1;
                }
                if (i11 == 0) {
                    return 0;
                }
                if (i11 == 1) {
                    return 4;
                }
                if (i11 != 2) {
                    return i11 != 3 ? -1 : 7;
                }
            case -1101904890:
                if (!orientation.equals(lBAtoRHGDs.inCD)) {
                    return -1;
                }
                if (i11 == 0) {
                    return 4;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        return i11 != 3 ? -1 : 0;
                    }
                    return 7;
                }
            case 200679386:
                if (!orientation.equals("ORIENTATION_180")) {
                    return -1;
                }
                if (i11 != 0) {
                    if (i11 == 1) {
                        return 7;
                    }
                    if (i11 != 2) {
                        return i11 != 3 ? -1 : 4;
                    }
                    return 0;
                }
            case 200680316:
                if (!orientation.equals("ORIENTATION_270")) {
                    return -1;
                }
                if (i11 == 0) {
                    return 7;
                }
                if (i11 == 1) {
                    return 0;
                }
                if (i11 != 2) {
                    return i11 != 3 ? -1 : 3;
                }
                return 4;
            default:
                return -1;
        }
    }
}
