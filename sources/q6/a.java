package q6;

import android.app.Application;
import android.net.NetworkRequest;
import h6.z;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static f a(int[] capabilities, int[] transports) {
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(transports, "transports");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(transports, "transports");
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i11 : capabilities) {
            try {
                builder.addCapability(i11);
            } catch (IllegalArgumentException unused) {
                z zVarA = z.a();
                int i12 = f.f36640b;
                int i13 = f.f36640b;
                zVarA.getClass();
            }
        }
        for (int i14 = 0; i14 < 3; i14++) {
            int i15 = g.f36642a[i14];
            if (!p40.i.n(i15, capabilities)) {
                try {
                    builder.removeCapability(i15);
                } catch (IllegalArgumentException unused2) {
                    z zVarA2 = z.a();
                    int i16 = f.f36640b;
                    int i17 = f.f36640b;
                    zVarA2.getClass();
                }
            }
        }
        for (int i18 : transports) {
            builder.addTransportType(i18);
        }
        NetworkRequest networkRequestBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(networkRequestBuild, "build(...)");
        return new f(networkRequestBuild);
    }

    public static String b() {
        String processName = Application.getProcessName();
        Intrinsics.checkNotNullExpressionValue(processName, "getProcessName(...)");
        return processName;
    }

    public static boolean c(NetworkRequest request, int i11) {
        Intrinsics.checkNotNullParameter(request, "request");
        return request.hasCapability(i11);
    }

    public static boolean d(NetworkRequest request, int i11) {
        Intrinsics.checkNotNullParameter(request, "request");
        return request.hasTransport(i11);
    }
}
