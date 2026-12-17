package q6;

import android.content.ComponentName;
import android.content.Context;
import h6.z;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    static {
        z.b("PackageManagerHelper");
    }

    public static void a(Context context, Class cls, boolean z5) {
        try {
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, cls.getName()));
            boolean z11 = false;
            if (componentEnabledSetting != 0 && componentEnabledSetting == 1) {
                z11 = true;
            }
            if (z5 == z11) {
                z.a().getClass();
            } else {
                context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z5 ? 1 : 2, 1);
                z.a().getClass();
            }
        } catch (Exception unused) {
            z.a().getClass();
        }
    }
}
