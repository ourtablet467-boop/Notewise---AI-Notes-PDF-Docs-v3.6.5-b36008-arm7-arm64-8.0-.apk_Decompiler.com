package kg;

import android.os.Build;
import com.huawei.hms.network.embedded.c4;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g0 f26275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f26276e;

    public a(String packageName, String versionName, String appBuildVersion, g0 currentProcessDetails, ArrayList appProcessDetails) {
        String deviceManufacturer = Build.MANUFACTURER;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(appBuildVersion, "appBuildVersion");
        Intrinsics.checkNotNullParameter(deviceManufacturer, "deviceManufacturer");
        Intrinsics.checkNotNullParameter(currentProcessDetails, "currentProcessDetails");
        Intrinsics.checkNotNullParameter(appProcessDetails, "appProcessDetails");
        this.f26272a = packageName;
        this.f26273b = versionName;
        this.f26274c = appBuildVersion;
        this.f26275d = currentProcessDetails;
        this.f26276e = appProcessDetails;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (Intrinsics.areEqual(this.f26272a, aVar.f26272a) && Intrinsics.areEqual(this.f26273b, aVar.f26273b) && Intrinsics.areEqual(this.f26274c, aVar.f26274c)) {
                    String str = Build.MANUFACTURER;
                    if (Intrinsics.areEqual(str, str) && Intrinsics.areEqual(this.f26275d, aVar.f26275d) && Intrinsics.areEqual(this.f26276e, aVar.f26276e)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f26276e.hashCode() + ((this.f26275d.hashCode() + k2.a.T(k2.a.T(k2.a.T(this.f26272a.hashCode() * 31, 31, this.f26273b), 31, this.f26274c), 31, Build.MANUFACTURER)) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.f26272a + ", versionName=" + this.f26273b + ", appBuildVersion=" + this.f26274c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.f26275d + ", appProcessDetails=" + this.f26276e + c4.f11940l;
    }
}
