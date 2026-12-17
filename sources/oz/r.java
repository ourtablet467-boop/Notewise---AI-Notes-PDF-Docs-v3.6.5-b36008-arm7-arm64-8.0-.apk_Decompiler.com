package oz;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import jr.DA.SBbC;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f33719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f33720b;

    static {
        int i11 = Build.VERSION.SDK_INT;
        String str = i11 >= 33 ? "android.permission.READ_MEDIA_IMAGES" : "android.permission.READ_EXTERNAL_STORAGE";
        f33719a = str;
        f33720b = i11 >= 34 ? new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"} : new String[]{str};
    }

    public static boolean a(Context context) {
        return b(context) != 3;
    }

    public static int b(Context context) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33 && j0.b.a(context, "android.permission.READ_MEDIA_IMAGES") == 0) {
            return 1;
        }
        if (i11 < 34 || j0.b.a(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0) {
            return j0.b.a(context, "android.permission.READ_EXTERNAL_STORAGE") == 0 ? 1 : 3;
        }
        return 2;
    }

    public static boolean c(Context context) {
        return Build.VERSION.SDK_INT >= 33 && j0.b.a(context, "android.permission.POST_NOTIFICATIONS") == 0;
    }

    public static void d(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", SBbC.eJxyAIcJNSArE, null));
        context.startActivity(intent);
    }
}
