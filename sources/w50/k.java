package w50;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;
import s50.v;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f43983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f43984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f43985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f43986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f43987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f43988f;

    static {
        String property;
        int i11 = v.f38987a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f43983a = property;
        f43984b = s50.f.h(100000L, 1L, LongCompanionObject.MAX_VALUE, "kotlinx.coroutines.scheduler.resolution.ns");
        int i12 = v.f38987a;
        if (i12 < 2) {
            i12 = 2;
        }
        f43985c = s50.f.i(i12, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f43986d = s50.f.i(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f43987e = TimeUnit.SECONDS.toNanos(s50.f.h(60L, 1L, LongCompanionObject.MAX_VALUE, "kotlinx.coroutines.scheduler.keep.alive.sec"));
        f43988f = g.f43978a;
    }
}
