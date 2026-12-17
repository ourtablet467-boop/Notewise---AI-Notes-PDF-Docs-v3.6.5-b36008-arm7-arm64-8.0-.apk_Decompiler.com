package com.huawei.stylus.penengine;

import android.content.Context;
import android.content.pm.PackageManager;
import com.huawei.stylus.penengine.version.IVersionInfo;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class VersionInfo {
    public static final int API_LEVEL_1 = 1;
    public static final int API_LEVEL_2 = 2;
    private static final int CURRENT_SDK_VERSIONCODE = 110100300;
    private static final String CURRENT_SDK_VERSIONNAME = "11.1.0.300";
    private static final String HUAWEI_PENKIT_RUNTIME_PACKAGE_NAME = "com.huawei.featurelayer.sharedfeature.stylus";
    private static final String TAG = "VersionInfo";
    private static final Pattern VERSION_STRING_PATTERN = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:\\.(\\d+))");
    private IVersionInfo versionInfo;

    public VersionInfo(IVersionInfo iVersionInfo) {
        this.versionInfo = iVersionInfo;
    }

    private IVersionInfo getObject() {
        return this.versionInfo;
    }

    public static boolean isKitRuntimeAvailable(Context context) {
        if (context == null) {
            return false;
        }
        try {
            if (context.getPackageManager().getPackageInfo(HUAWEI_PENKIT_RUNTIME_PACKAGE_NAME, 0) != null) {
                return true;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    private boolean isVersionCompatible(String str, int i11) {
        String versionName;
        if (getObject() != null && (versionName = getObject().getVersionName()) != null && versionName.length() != 0) {
            Pattern pattern = VERSION_STRING_PATTERN;
            Matcher matcher = pattern.matcher(versionName);
            Matcher matcher2 = pattern.matcher(str);
            if (matcher.matches() && matcher2.matches()) {
                try {
                    if (Integer.parseInt(matcher.group(1)) == Integer.parseInt(matcher2.group(1))) {
                        return true;
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return false;
    }

    public int getApiLevel() {
        if (getObject() != null) {
            return getObject().getApiLevel();
        }
        return -1;
    }

    public boolean isAllCompatible() {
        return isVersionCompatible("11.1.0.300", 110100300);
    }
}
