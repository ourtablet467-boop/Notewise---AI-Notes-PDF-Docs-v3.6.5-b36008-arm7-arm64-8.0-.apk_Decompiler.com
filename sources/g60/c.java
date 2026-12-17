package g60;

import kotlin.jvm.internal.Intrinsics;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f20304a;

    static {
        Object objA;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            Intrinsics.checkNotNullExpressionValue(property, "getProperty(...)");
            objA = k50.r.P(property);
        } catch (Throwable th2) {
            objA = sc.a(th2);
        }
        if (objA instanceof o40.i) {
            objA = null;
        }
        Integer num = (Integer) objA;
        f20304a = num != null ? num.intValue() : com.huawei.hms.network.embedded.k.e.f12587b;
    }
}
