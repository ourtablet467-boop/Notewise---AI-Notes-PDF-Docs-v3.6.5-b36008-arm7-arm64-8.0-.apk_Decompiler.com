package oz;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Range;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.network.inner.utils.CheckConfigUtils;
import com.yygg.note.app.BuildConfig;
import com.yygg.note.app.R;
import cy.a0;
import cy.z;
import dx.v0;
import java.time.Duration;
import java.util.Locale;
import na.wd;
import uc.d1;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Range f33645a = new Range(50, 200);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Range f33646b = new Range(0, 100);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final cy.u f33647c = wd.o("#FF61A0FF");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final cy.u f33648d = wd.o("#FFFF6A61");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Duration f33649e = Duration.ofSeconds(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Range f33650f = new Range(Float.valueOf(0.5f), Float.valueOf(10.0f));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Duration f33651g = Duration.ofSeconds(60);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Duration f33652h = Duration.ofDays(14);

    public static f1 a(Context context) {
        return f1.x(wd.a(context.getColor(R.color.folder_color_blue)), wd.a(context.getColor(R.color.folder_color_green)), wd.a(context.getColor(R.color.folder_color_yellow)), wd.a(context.getColor(R.color.folder_color_orange)), wd.a(context.getColor(R.color.folder_color_red)), wd.a(context.getColor(R.color.folder_color_purple)));
    }

    public static String b(Context context) {
        try {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th2) {
            xm.c.m(th2);
            return "";
        }
    }

    public static a0 c(Context context) {
        z zVarW = a0.w();
        zVarW.m(e());
        zVarW.l(b(context));
        zVarW.o("android");
        zVarW.n(Build.VERSION.RELEASE);
        zVarW.j(BuildConfig.VERSION_NAME);
        return (a0) zVarW.m19build();
    }

    public static Locale d() {
        LocaleList locales = Resources.getSystem().getConfiguration().getLocales();
        return locales.isEmpty() ? Locale.getDefault() : locales.get(0);
    }

    public static String e() {
        String str = Build.BRAND;
        String str2 = Build.MODEL;
        int length = str.length();
        int iCharCount = 0;
        int iCharCount2 = 0;
        while (true) {
            if (iCharCount2 >= length) {
                int length2 = str2.length();
                while (iCharCount < length2) {
                    int iCodePointAt = str2.codePointAt(iCharCount);
                    if (!Character.isWhitespace(iCodePointAt)) {
                        break;
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                return GrsBaseInfo.CountryCodeSource.UNKNOWN;
            }
            int iCodePointAt2 = str.codePointAt(iCharCount2);
            if (!Character.isWhitespace(iCodePointAt2)) {
                break;
            }
            iCharCount2 += Character.charCount(iCodePointAt2);
        }
        return str2.startsWith(str) ? str2 : xt.c.d(str, com.huawei.hms.network.ai.a0.f11194n, str2);
    }

    public static int f() {
        double dPow = 0.0d;
        for (int i11 = 0; i11 < 100; i11++) {
            dPow += Math.pow(1.0019999742507935d, i11);
        }
        return (int) Math.floor(Math.sqrt(Math.pow(Math.cos(0.5d), 2.0d) + Math.pow(Math.sin(0.5d), 2.0d) + dPow));
    }

    public static int g(v0 v0Var) {
        if (!yo.b.c().c("enableAds") && v0Var.t()) {
            return 50;
        }
        return CheckConfigUtils.Constants.MAX_REQUEST_DISCRETE_TIME;
    }

    public static boolean h(Context context) {
        String str;
        PackageManager packageManager = context.getPackageManager();
        return (Build.VERSION.SDK_INT >= 27 && packageManager.hasSystemFeature("android.hardware.type.pc")) || packageManager.hasSystemFeature("org.chromium.arc") || packageManager.hasSystemFeature("org.chromium.arc.device_management") || Build.DEVICE.matches(".+_cheets|cheets_.+") || ((str = Build.MODEL) != null && str.startsWith("sdk_gpc_"));
    }

    public static boolean i(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        String strY = telephonyManager.getNetworkCountryIso() != null ? tc.b.y(telephonyManager.getNetworkCountryIso()) : "";
        String strY2 = telephonyManager.getSimCountryIso() != null ? tc.b.y(telephonyManager.getSimCountryIso()) : "";
        Locale localeD = d();
        return f1.r(strY, strY2, tc.b.y(localeD.getCountry())).stream().anyMatch(new bt.i(f1.q("CHN", com.huawei.hms.feature.dynamic.f.e.f10583e), 11)) || new d1(localeD.getLanguage()).stream().anyMatch(new bt.i(new d1("zh-Hans"), 12));
    }
}
