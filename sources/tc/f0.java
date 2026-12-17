package tc;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f40209a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.ClassLoader, java.lang.Class[], java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.reflect.Method] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    static {
        ?? Invoke;
        ?? method = 0;
        try {
            Invoke = Class.forName("sun.misc.SharedSecrets", false, method).getMethod("getJavaLangAccess", method).invoke(method, method);
        } catch (ThreadDeath e10) {
            throw e10;
        } catch (Throwable unused) {
            Invoke = method;
        }
        f40209a = Invoke;
        if (Invoke != 0) {
            try {
                Class.forName("sun.misc.JavaLangAccess", false, method).getMethod("getStackTraceElement", Throwable.class, Integer.TYPE);
            } catch (ThreadDeath e11) {
                throw e11;
            } catch (Throwable unused2) {
            }
        }
        if (Invoke == 0) {
            return;
        }
        try {
            try {
                method = Class.forName("sun.misc.JavaLangAccess", false, method).getMethod("getStackTraceDepth", Throwable.class);
            } catch (ThreadDeath e12) {
                throw e12;
            } catch (Throwable unused3) {
            }
            if (method == 0) {
                return;
            }
            method.invoke(Invoke, new Throwable());
        } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused4) {
        }
    }
}
