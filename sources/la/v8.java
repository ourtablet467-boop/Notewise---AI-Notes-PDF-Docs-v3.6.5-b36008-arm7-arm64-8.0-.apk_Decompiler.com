package la;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class v8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f27588a;

    public static void a(Context context) {
        if (context != null && f27588a == null) {
            f27588a = context.getApplicationContext();
        }
    }
}
