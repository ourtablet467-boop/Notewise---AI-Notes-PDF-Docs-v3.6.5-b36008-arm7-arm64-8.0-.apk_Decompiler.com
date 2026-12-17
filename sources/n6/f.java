package n6;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import h6.z;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f29907a = 0;

    static {
        Intrinsics.checkNotNullExpressionValue(z.b("NetworkStateTracker"), "tagWithPrefix(...)");
    }

    public static final l6.f a(ConnectivityManager connectivityManager, boolean z5) {
        boolean z11;
        boolean zHasCapability;
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            boolean z12 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
            Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
            try {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                zHasCapability = networkCapabilities != null ? networkCapabilities.hasCapability(16) : false;
            } catch (SecurityException unused) {
                z.a().getClass();
            }
            z11 = z5;
            try {
                return new l6.f(z12, zHasCapability, connectivityManager.isActiveNetworkMetered(), (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) ? false : true, z11);
            } catch (SecurityException unused2) {
                z.a().getClass();
                return new l6.f(false, false, false, true, z11);
            }
        } catch (SecurityException unused3) {
            z11 = z5;
            z.a().getClass();
            return new l6.f(false, false, false, true, z11);
        }
    }
}
