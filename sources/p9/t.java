package p9;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import com.yygg.note.app.R;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import na.bg;
import v00.EMc.BQOEwofRsxA;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w.k f34575a = new w.k(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Locale f34576b;

    public static String a(Context context, int i11) {
        Resources resources = context.getResources();
        switch (i11) {
            case 1:
                return resources.getString(R.string.common_google_play_services_install_title);
            case 2:
                return resources.getString(R.string.common_google_play_services_update_title);
            case 3:
                return resources.getString(R.string.common_google_play_services_enable_title);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                return e(context, "common_google_play_services_invalid_account_title");
            case 7:
                return e(context, "common_google_play_services_network_error_title");
            case 8:
            case 9:
            case 10:
            case 11:
            case 16:
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                new StringBuilder(String.valueOf(i11).length() + 22);
                return null;
            case 17:
                return e(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                return e(context, "common_google_play_services_restricted_profile_title");
        }
    }

    public static String c(Context context) {
        String packageName = context.getPackageName();
        try {
            Context context2 = y9.b.a(context).f2547b;
            return context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    public static String d(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String strE = e(context, str);
        if (strE == null) {
            strE = resources.getString(R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, strE, str2);
    }

    public static String e(Context context, String str) {
        Resources resourcesForApplication;
        w.k kVar = f34575a;
        synchronized (kVar) {
            try {
                Locale localeB = bg.a(context.getResources().getConfiguration()).b(0);
                if (!localeB.equals(f34576b)) {
                    kVar.clear();
                    f34576b = localeB;
                }
                String str2 = (String) kVar.get(str);
                if (str2 != null) {
                    return str2;
                }
                AtomicBoolean atomicBoolean = n9.g.f29951a;
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
                } catch (PackageManager.NameNotFoundException unused) {
                    resourcesForApplication = null;
                }
                if (resourcesForApplication != null) {
                    int identifier = resourcesForApplication.getIdentifier(str, "string", "com.google.android.gms");
                    if (identifier == 0) {
                        new StringBuilder(str.length() + 18);
                    } else {
                        String string = resourcesForApplication.getString(identifier);
                        if (!TextUtils.isEmpty(string)) {
                            kVar.put(str, string);
                            return string;
                        }
                        new StringBuilder(str.length() + 20);
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static String b(Context context, int i11) {
        Resources resources = context.getResources();
        String strC = c(context);
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        if (i11 != 7) {
                            if (i11 != 9) {
                                if (i11 != 20) {
                                    switch (i11) {
                                        case 16:
                                            return d(context, "common_google_play_services_api_unavailable_text", strC);
                                        case 17:
                                            return d(context, BQOEwofRsxA.XNeekBxLwTn, strC);
                                        case 18:
                                            return resources.getString(R.string.common_google_play_services_updating_text, strC);
                                        default:
                                            return resources.getString(R.string.common_google_play_services_unknown_issue, strC);
                                    }
                                }
                                return d(context, "common_google_play_services_restricted_profile_text", strC);
                            }
                            return resources.getString(R.string.common_google_play_services_unsupported_text, strC);
                        }
                        return d(context, "common_google_play_services_network_error_text", strC);
                    }
                    return d(context, "common_google_play_services_invalid_account_text", strC);
                }
                return resources.getString(R.string.common_google_play_services_enable_text, strC);
            }
            if (w9.b.e(context)) {
                return resources.getString(R.string.common_google_play_services_wear_update_text);
            }
            return resources.getString(R.string.common_google_play_services_update_text, strC);
        }
        return resources.getString(R.string.common_google_play_services_install_text, strC);
    }
}
