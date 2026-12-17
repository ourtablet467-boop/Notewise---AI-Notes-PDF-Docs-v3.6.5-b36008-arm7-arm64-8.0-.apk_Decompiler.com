package na;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class qh {
    public static boolean a(int i11) {
        if (i11 == 8 || i11 == 7) {
            return true;
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 31 || (i11 != 26 && i11 != 27)) {
            return i12 >= 33 && i11 == 30;
        }
        return true;
    }
}
