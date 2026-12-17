package na;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class ug {
    public static boolean a(int i11) {
        return (i11 & com.huawei.hms.network.embedded.b2.f11821e) != 0;
    }

    public static boolean b(int i11) {
        if (i11 != 15 && i11 != 255) {
            if (i11 == 32768) {
                if (Build.VERSION.SDK_INT >= 30) {
                }
                return false;
            }
            if (i11 != 32783) {
                if (i11 == 33023 || i11 == 0) {
                }
                return false;
            }
            int i12 = Build.VERSION.SDK_INT;
            if (i12 < 28 || i12 > 29) {
            }
            return false;
        }
        return true;
    }
}
