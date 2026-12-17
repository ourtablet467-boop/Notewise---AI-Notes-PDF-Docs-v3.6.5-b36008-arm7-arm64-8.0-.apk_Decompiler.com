package l6;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import h6.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f27129a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f27130b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f27131c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static NetworkCapabilities f27132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f27133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Boolean f27134f;

    public static boolean a(NetworkRequest networkRequest, NetworkCapabilities networkCapabilities) {
        Boolean bool = f27134f;
        Intrinsics.checkNotNull(bool);
        return !bool.booleanValue() && networkRequest.canBeSatisfiedBy(networkCapabilities);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void b() {
        ArrayList arrayList = new ArrayList();
        synchronized (f27130b) {
            try {
                if (!f27133e || f27134f == null) {
                    z zVarA = z.a();
                    int i11 = l.f27142a;
                    zVarA.getClass();
                    return;
                }
                for (Map.Entry entry : f27131c.entrySet()) {
                    d50.a aVar = (d50.a) entry.getKey();
                    NetworkRequest networkRequest = (NetworkRequest) entry.getValue();
                    h hVar = f27129a;
                    NetworkCapabilities networkCapabilities = f27132d;
                    hVar.getClass();
                    arrayList.add(new o40.h(aVar, a(networkRequest, networkCapabilities) ? a.f27119a : new b(7)));
                }
                int size = arrayList.size();
                int i12 = 0;
                while (i12 < size) {
                    Object obj = arrayList.get(i12);
                    i12++;
                    o40.h hVar2 = (o40.h) obj;
                    ((d50.a) hVar2.f31491b).invoke((c) hVar2.f31492c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(Network network, boolean z5) {
        Intrinsics.checkNotNullParameter(network, "network");
        z zVarA = z.a();
        int i11 = l.f27142a;
        zVarA.getClass();
        synchronized (f27130b) {
            try {
                if (Intrinsics.areEqual(f27134f, Boolean.valueOf(z5))) {
                    return;
                }
                f27134f = Boolean.valueOf(z5);
                b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
        z zVarA = z.a();
        int i11 = l.f27142a;
        zVarA.getClass();
        synchronized (f27130b) {
            try {
                f27132d = networkCapabilities;
                f27133e = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        b();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        z zVarA = z.a();
        int i11 = l.f27142a;
        zVarA.getClass();
        synchronized (f27130b) {
            try {
                f27132d = null;
                Iterator it = f27131c.keySet().iterator();
                while (it.hasNext()) {
                    ((d50.a) it.next()).invoke(new b(7));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
