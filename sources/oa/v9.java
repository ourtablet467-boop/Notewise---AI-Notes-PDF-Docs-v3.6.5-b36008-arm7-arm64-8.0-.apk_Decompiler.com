package oa;

import android.os.Build;
import android.os.Trace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class v9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f32400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f32401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f32402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f32403d;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static void a(Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static boolean b() {
        if (Build.VERSION.SDK_INT >= 29) {
            return v5.a.c();
        }
        try {
            if (f32401b == null) {
                f32400a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f32401b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f32401b.invoke(null, Long.valueOf(f32400a))).booleanValue();
        } catch (Exception e10) {
            a(e10);
            return false;
        }
    }

    public static String c(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }
}
