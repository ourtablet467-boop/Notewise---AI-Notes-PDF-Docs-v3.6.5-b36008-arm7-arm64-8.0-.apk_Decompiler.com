package la;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class x8 {
    public static String a(String str) {
        Context context = v8.f27588a;
        if (context != null) {
            try {
                return context.getPackageManager().getPackageInfo(str, 0).versionName;
            } catch (PackageManager.NameNotFoundException e10) {
                e10.getMessage();
            } catch (Exception e11) {
                e11.getMessage();
            } catch (Throwable unused) {
            }
        }
        return "";
    }
}
