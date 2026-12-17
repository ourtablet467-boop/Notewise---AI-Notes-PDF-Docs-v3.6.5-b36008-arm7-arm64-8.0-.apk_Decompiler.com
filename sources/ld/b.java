package ld;

import java.util.Map;
import na.lb;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f27641d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f27643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f27644c;

    public b(long j11, long j12, String str) {
        e0.d(str);
        this.f27642a = str;
        this.f27644c = j11;
        this.f27643b = j12;
    }

    public static b a(String str) {
        e0.g(str);
        Map mapA = lb.a(str);
        long jB = b("iat", mapA);
        return new b((b("exp", mapA) - jB) * 1000, jB * 1000, str);
    }

    public static long b(String str, Map map) {
        e0.g(map);
        e0.d(str);
        Integer num = (Integer) map.get(str);
        if (num == null) {
            return 0L;
        }
        return num.longValue();
    }
}
