package n9;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesMissingManifestValueException;
import com.huawei.hms.network.ai.a0;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.yygg.note.app.R;
import java.util.concurrent.atomic.AtomicBoolean;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f29949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f29950b;

    static {
        AtomicBoolean atomicBoolean = g.f29951a;
        f29949a = 12451000;
        f29950b = new f();
    }

    public static int a(Context context) {
        AtomicBoolean atomicBoolean = g.f29951a;
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    public Intent b(Context context, int i11, String str) {
        if (i11 != 1 && i11 != 2) {
            if (i11 != 3) {
                return null;
            }
            Uri uriFromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(uriFromParts);
            return intent;
        }
        if (context != null && w9.b.e(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb2 = new StringBuilder("gcore_");
        sb2.append(f29949a);
        sb2.append(a0.f11194n);
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
        }
        sb2.append(a0.f11194n);
        if (context != null) {
            sb2.append(context.getPackageName());
        }
        sb2.append(a0.f11194n);
        if (context != null) {
            try {
                sb2.append(y9.b.a(context).e(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string = sb2.toString();
        Intent intent3 = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
        Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter(DiagnosticsEntry.ID_KEY, "com.google.android.gms");
        if (!TextUtils.isEmpty(string)) {
            builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
        }
        intent3.setData(builderAppendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }

    public int c(Context context) {
        return d(context, f29949a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0227  */
    /* JADX WARN: Code duplicated, block: B:102:0x022d  */
    /* JADX WARN: Code duplicated, block: B:108:0x024e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0254  */
    /* JADX WARN: Code duplicated, block: B:112:0x0258  */
    /* JADX WARN: Code duplicated, block: B:56:0x011d  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:91:0x01db  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f4  */
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public int d(Context context, int i11) {
        boolean z5;
        PackageInfo packageInfo;
        int i12;
        int i13;
        int i14;
        ApplicationInfo applicationInfo;
        AtomicBoolean atomicBoolean = g.f29951a;
        try {
            context.getResources().getString(R.string.common_google_play_services_unknown_issue);
        } catch (Throwable unused) {
        }
        boolean zB = true;
        if (!"com.google.android.gms".equals(context.getPackageName()) && !g.f29954d.get()) {
            synchronized (e0.f34454a) {
                try {
                    if (!e0.f34455b) {
                        e0.f34455b = true;
                        try {
                            Bundle bundle = y9.b.a(context).b(context.getPackageName(), 128).metaData;
                            if (bundle != null) {
                                bundle.getString("com.google.app.id");
                                e0.f34456c = bundle.getInt("com.google.android.gms.version");
                            }
                        } catch (PackageManager.NameNotFoundException e10) {
                            Log.wtf("MetadataValueReader", "This should never happen.", e10);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            int i15 = e0.f34456c;
            if (i15 == 0) {
                throw new GooglePlayServicesMissingManifestValueException();
            }
            if (i15 != 12451000) {
                int i16 = f29949a;
                StringBuilder sb2 = new StringBuilder(String.valueOf(i16).length() + 104 + String.valueOf(i15).length() + 194);
                sb2.append("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ");
                sb2.append(i16);
                sb2.append(" but found ");
                sb2.append(i15);
                sb2.append(".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
                throw new GooglePlayServicesIncorrectManifestValueException(sb2.toString());
            }
        }
        if (w9.b.e(context)) {
            z5 = false;
        } else {
            if (w9.b.f44134e == null) {
                w9.b.f44134e = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.embedded"));
            }
            if (w9.b.f44134e.booleanValue()) {
                z5 = false;
            } else {
                z5 = true;
            }
        }
        e0.b(i11 >= 0);
        String packageName = context.getPackageName();
        PackageManager packageManager = context.getPackageManager();
        int i17 = 9;
        if (z5) {
            try {
                packageInfo = packageManager.getPackageInfo("com.android.vending", Build.VERSION.SDK_INT >= 28 ? 134225984 : 8256);
            } catch (PackageManager.NameNotFoundException unused2) {
                String.valueOf(packageName).concat(" requires the Google Play Store, but it is missing.");
            }
        } else {
            packageInfo = null;
        }
        try {
            PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.gms", Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
            h.a(context);
            if (!h.c(packageInfo2, true)) {
                String.valueOf(packageName).concat(" requires Google Play services, but their signature is invalid.");
            } else if (z5) {
                e0.g(packageInfo);
                if (!h.c(packageInfo, true)) {
                    String.valueOf(packageName).concat(" requires Google Play Store, but its signature is invalid.");
                } else if (z5 || packageInfo == null || packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                    i12 = packageInfo2.versionCode;
                    i13 = -1;
                    if (i12 == -1) {
                        i14 = -1;
                    } else {
                        i14 = i12 / 1000;
                    }
                    if (i11 != -1) {
                        i13 = i11 / 1000;
                    }
                    if (i14 < i13) {
                        new StringBuilder(String.valueOf(packageName).length() + 49 + String.valueOf(i11).length() + 11 + String.valueOf(i12).length());
                        i17 = 2;
                    } else {
                        applicationInfo = packageInfo2.applicationInfo;
                        if (applicationInfo == null) {
                            try {
                                applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                            } catch (PackageManager.NameNotFoundException e11) {
                                Log.wtf("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they're missing when getting application info."), e11);
                                i17 = 1;
                            }
                        }
                        if (applicationInfo.enabled) {
                            i17 = 0;
                        } else {
                            i17 = 3;
                        }
                    }
                } else {
                    String.valueOf(packageName).concat(" requires Google Play Store, but its signature doesn't match that of Google Play services.");
                }
            } else if (z5) {
                i12 = packageInfo2.versionCode;
                i13 = -1;
                if (i12 == -1) {
                    i14 = -1;
                } else {
                    i14 = i12 / 1000;
                }
                if (i11 != -1) {
                    i13 = i11 / 1000;
                }
                if (i14 < i13) {
                    new StringBuilder(String.valueOf(packageName).length() + 49 + String.valueOf(i11).length() + 11 + String.valueOf(i12).length());
                    i17 = 2;
                } else {
                    applicationInfo = packageInfo2.applicationInfo;
                    if (applicationInfo == null) {
                        applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                    }
                    if (applicationInfo.enabled) {
                        i17 = 3;
                    } else {
                        i17 = 0;
                    }
                }
            } else {
                i12 = packageInfo2.versionCode;
                i13 = -1;
                if (i12 == -1) {
                    i14 = -1;
                } else {
                    i14 = i12 / 1000;
                }
                if (i11 != -1) {
                    i13 = i11 / 1000;
                }
                if (i14 < i13) {
                    new StringBuilder(String.valueOf(packageName).length() + 49 + String.valueOf(i11).length() + 11 + String.valueOf(i12).length());
                    i17 = 2;
                } else {
                    applicationInfo = packageInfo2.applicationInfo;
                    if (applicationInfo == null) {
                        applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                    }
                    if (applicationInfo.enabled) {
                        i17 = 3;
                    } else {
                        i17 = 0;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused3) {
            String.valueOf(packageName).concat(" requires Google Play services, but they are missing.");
        }
        if (i17 != 18) {
            zB = i17 == 1 ? g.b(context) : false;
        }
        if (zB) {
            return 18;
        }
        return i17;
    }
}
