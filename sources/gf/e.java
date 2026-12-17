package gf;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.onesignal.user.internal.operations.impl.executors.jQz.pXMeoIIoiRI;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f20493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f20494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f20495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20497f = 0;

    public /* synthetic */ e(Context context, int i11) {
        this.f20492a = i11;
        this.f20493b = context;
    }

    public static String c(dd.h hVar) {
        hVar.a();
        dd.i iVar = hVar.f16866c;
        String str = iVar.f16878e;
        if (str != null) {
            return str;
        }
        hVar.a();
        String str2 = iVar.f16875b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] strArrSplit = str2.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    public final synchronized String a() {
        int i11 = this.f20492a;
        synchronized (this) {
            switch (i11) {
                case 0:
                    try {
                        if (this.f20494c == null) {
                            f();
                        }
                        return this.f20494c;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                default:
                    try {
                        if (this.f20494c == null) {
                            f();
                        }
                        return this.f20494c;
                    } catch (Throwable th3) {
                        throw th3;
                    }
            }
        }
    }

    public PackageInfo d(String str) {
        try {
            return this.f20493b.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            new StringBuilder(String.valueOf(e10).length() + 23);
            return null;
        }
    }

    public boolean e() {
        int i11;
        synchronized (this) {
            i11 = this.f20497f;
            if (i11 == 0) {
                PackageManager packageManager = this.f20493b.getPackageManager();
                if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                    i11 = 0;
                } else {
                    Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
                    intent.setPackage("com.google.android.gms");
                    List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
                    if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.size() <= 0) {
                        this.f20497f = 2;
                    } else {
                        this.f20497f = 2;
                    }
                    i11 = 2;
                }
            }
        }
        return i11 != 0;
    }

    public final synchronized void f() {
        PackageInfo packageInfo;
        int i11 = this.f20492a;
        synchronized (this) {
            switch (i11) {
                case 0:
                    PackageInfo packageInfoD = d(this.f20493b.getPackageName());
                    if (packageInfoD != null) {
                        this.f20494c = Integer.toString(packageInfoD.versionCode);
                        this.f20495d = packageInfoD.versionName;
                        break;
                    }
                    return;
                default:
                    try {
                        packageInfo = this.f20493b.getPackageManager().getPackageInfo(this.f20493b.getPackageName(), 0);
                        break;
                    } catch (PackageManager.NameNotFoundException e10) {
                        e10.toString();
                        packageInfo = null;
                    }
                    if (packageInfo != null) {
                        this.f20494c = Integer.toString(packageInfo.versionCode);
                        this.f20495d = packageInfo.versionName;
                        break;
                    }
                    return;
            }
        }
    }

    public static String b(dd.h hVar) {
        hVar.a();
        dd.i iVar = hVar.f16866c;
        String str = iVar.f16878e;
        if (str != null) {
            return str;
        }
        hVar.a();
        String str2 = iVar.f16875b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] strArrSplit = str2.split(pXMeoIIoiRI.ZPyGwObdgrh);
        if (strArrSplit.length < 2) {
            return null;
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }
}
