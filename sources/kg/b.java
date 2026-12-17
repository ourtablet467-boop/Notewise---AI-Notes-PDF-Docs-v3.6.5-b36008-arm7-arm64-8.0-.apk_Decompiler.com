package kg;

import android.os.Build;
import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f26282b;

    public b(String appId, a androidAppInfo) {
        String deviceModel = Build.MODEL;
        String osVersion = Build.VERSION.RELEASE;
        a0 logEnvironment = a0.LOG_ENVIRONMENT_PROD;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter("3.0.6", "sessionSdkVersion");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(logEnvironment, "logEnvironment");
        Intrinsics.checkNotNullParameter(androidAppInfo, "androidAppInfo");
        this.f26281a = appId;
        this.f26282b = androidAppInfo;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (Intrinsics.areEqual(this.f26281a, bVar.f26281a)) {
                    String str = Build.MODEL;
                    if (Intrinsics.areEqual(str, str) && Intrinsics.areEqual("3.0.6", "3.0.6")) {
                        String str2 = Build.VERSION.RELEASE;
                        if (Intrinsics.areEqual(str2, str2)) {
                            a0 a0Var = a0.LOG_ENVIRONMENT_PROD;
                            if (!Intrinsics.areEqual(this.f26282b, bVar.f26282b)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f26282b.hashCode() + ((a0.LOG_ENVIRONMENT_PROD.hashCode() + k2.a.T((((Build.MODEL.hashCode() + (this.f26281a.hashCode() * 31)) * 31) + 48517565) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.f26281a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.6, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + a0.LOG_ENVIRONMENT_PROD + ", androidAppInfo=" + this.f26282b + c4.f11940l;
    }
}
