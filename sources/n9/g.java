package n9;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f29952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f29953c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f29955e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f29951a = new AtomicBoolean();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f29954d = new AtomicBoolean();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static boolean a(Context context) {
        if (!f29953c) {
            try {
                PackageInfo packageInfoE = y9.b.a(context).e("com.google.android.gms", Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
                h.a(context);
                if (packageInfoE == null || h.c(packageInfoE, false) || !h.c(packageInfoE, true)) {
                    f29952b = false;
                } else {
                    f29952b = true;
                }
                f29953c = true;
            } catch (PackageManager.NameNotFoundException unused) {
                f29953c = true;
            } catch (Throwable th2) {
                f29953c = true;
                throw th2;
            }
        }
        return f29952b || !ao.r.COLLECTION_NAME.equals(Build.TYPE);
    }

    public static boolean b(Context context) {
        try {
            Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
            while (it.hasNext()) {
                if ("com.google.android.gms".equals(it.next().getAppPackageName())) {
                    return true;
                }
            }
            return context.getPackageManager().getApplicationInfo("com.google.android.gms", 8192).enabled;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }
}
