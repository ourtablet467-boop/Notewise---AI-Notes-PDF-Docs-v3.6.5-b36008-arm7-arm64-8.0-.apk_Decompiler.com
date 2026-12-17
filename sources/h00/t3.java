package h00;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class t3 implements z1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f21425c = Logger.getLogger(t3.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Constructor f21426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f21427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final RuntimeException f21428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object[] f21429g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f21430b;

    static {
        Method method;
        Constructor<?> constructor;
        try {
            Class<?> cls = Class.forName("java.util.concurrent.atomic.LongAdder");
            method = cls.getMethod("add", Long.TYPE);
            try {
                cls.getMethod("sum", null);
                Constructor<?>[] constructors = cls.getConstructors();
                int length = constructors.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        constructor = null;
                        break;
                    }
                    constructor = constructors[i11];
                    if (constructor.getParameterTypes().length == 0) {
                        break;
                    } else {
                        i11++;
                    }
                }
                th = null;
            } catch (Throwable th2) {
                th = th2;
                f21425c.log(Level.FINE, "LongAdder can not be found via reflection, this is normal for JDK7 and below", th);
                constructor = null;
            }
        } catch (Throwable th3) {
            th = th3;
            method = null;
        }
        if (th != null || constructor == null) {
            f21426d = null;
            f21427e = null;
            f21428f = new RuntimeException(th);
        } else {
            f21426d = constructor;
            f21427e = method;
            f21428f = null;
        }
        f21429g = new Object[]{1L};
    }

    public t3() {
        RuntimeException runtimeException = f21428f;
        if (runtimeException != null) {
            throw runtimeException;
        }
        try {
            this.f21430b = f21426d.newInstance(null);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    @Override // h00.z1
    public final void k() {
        try {
            f21427e.invoke(this.f21430b, f21429g);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }
}
