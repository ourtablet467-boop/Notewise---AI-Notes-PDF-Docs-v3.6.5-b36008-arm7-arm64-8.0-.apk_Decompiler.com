package j20;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f24523a;

    static {
        double d11;
        String property = System.getProperty("java.specification.version");
        if (property != null) {
            try {
                d11 = Double.parseDouble(property);
            } catch (NumberFormatException unused) {
                d11 = -1.0d;
            }
        } else {
            d11 = -1.0d;
        }
        boolean z5 = false;
        if (Boolean.parseBoolean(g10.c.b("otel.java.experimental.exporter.unsafe.enabled", (d11 == -1.0d || d11 > 22.0d) ? "false" : "true"))) {
            try {
                Class.forName("sun.misc.Unsafe", false, r.class.getClassLoader());
                if (q.f24522a != null) {
                    z5 = true;
                }
            } catch (ClassNotFoundException unused2) {
            }
        }
        f24523a = z5;
    }

    public static int a() {
        return q.f24522a.arrayBaseOffset(byte[].class);
    }

    public static byte b(long j11, String str) {
        return q.f24522a.getByte(str, j11);
    }

    public static long c(long j11, Object obj) {
        return q.f24522a.getLong(obj, j11);
    }

    public static Object d(long j11, String str) {
        return q.f24522a.getObject(str, j11);
    }

    public static long e(Field field) {
        return q.f24522a.objectFieldOffset(field);
    }
}
