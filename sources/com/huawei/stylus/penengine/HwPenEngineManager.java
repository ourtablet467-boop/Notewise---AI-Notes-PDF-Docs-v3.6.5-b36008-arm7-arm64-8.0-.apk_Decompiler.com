package com.huawei.stylus.penengine;

import android.content.Context;
import com.huawei.penkit.impl.KitManager;
import com.huawei.stylus.penengine.version.IVersionInfo;
import java.util.NoSuchElementException;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class HwPenEngineManager {
    private static final String KIT_MANAGER = "com.huawei.penkit.impl.KitManager";
    private static final String TAG = "HwPenEngineManager";
    private static int sApiLevel = -1;

    private HwPenEngineManager() {
    }

    public static int getApiLevel() {
        return sApiLevel;
    }

    private static Optional<VersionInfo> getVersionInfo(KitManager kitManager) {
        if (kitManager == null) {
            return Optional.empty();
        }
        IVersionInfo versionInfo = kitManager.getVersionInfo();
        return versionInfo != null ? Optional.ofNullable(new VersionInfo(versionInfo)) : Optional.empty();
    }

    public static boolean isApiLevelCompatible(int i11) {
        return i11 >= 1 && getApiLevel() >= i11;
    }

    public static boolean isEngineRuntimeAvailable(Context context) {
        if (context != null && VersionInfo.isKitRuntimeAvailable(context)) {
            try {
                Class.forName(KIT_MANAGER);
                VersionInfo versionInfo = getVersionInfo(new KitManager(context)).get();
                sApiLevel = versionInfo.getApiLevel();
                return versionInfo.isAllCompatible();
            } catch (ClassNotFoundException | NoSuchElementException unused) {
                return false;
            }
        }
        return false;
    }

    public static boolean isSupportFeature(Context context, int i11) {
        if (isEngineRuntimeAvailable(context)) {
            return isApiLevelCompatible(i11);
        }
        return false;
    }
}
