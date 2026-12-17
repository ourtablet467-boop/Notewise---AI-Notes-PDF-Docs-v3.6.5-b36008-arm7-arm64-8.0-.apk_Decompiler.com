package i0;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f22680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f22681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f22682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f22683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f22684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Method f22685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Handler f22686g = new Handler(Looper.getMainLooper());

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0092  */
    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    /* JADX WARN: Code duplicated, block: B:34:0x009e  */
    static {
        Class<?> cls;
        Field declaredField;
        Field declaredField2;
        Method declaredMethod;
        Class cls2;
        Method declaredMethod2;
        Class cls3;
        int i11;
        Method method = null;
        try {
            cls = Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            cls = null;
        }
        f22680a = cls;
        try {
            declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
        } catch (Throwable unused2) {
            declaredField = null;
        }
        f22681b = declaredField;
        try {
            declaredField2 = Activity.class.getDeclaredField("mToken");
            declaredField2.setAccessible(true);
        } catch (Throwable unused3) {
            declaredField2 = null;
        }
        f22682c = declaredField2;
        Class cls4 = f22680a;
        Class cls5 = Boolean.TYPE;
        if (cls4 != null) {
            try {
                declaredMethod = cls4.getDeclaredMethod("performStopActivity", IBinder.class, cls5, String.class);
                declaredMethod.setAccessible(true);
            } catch (Throwable unused4) {
                declaredMethod = null;
            }
            f22683d = declaredMethod;
            cls2 = f22680a;
            if (cls2 == null) {
                try {
                    declaredMethod2 = cls2.getDeclaredMethod("performStopActivity", IBinder.class, cls5);
                    declaredMethod2.setAccessible(true);
                } catch (Throwable unused5) {
                    declaredMethod2 = null;
                }
                f22684e = declaredMethod2;
                cls3 = f22680a;
                i11 = Build.VERSION.SDK_INT;
                if (i11 != 26 || i11 == 27) {
                    if (cls3 != null) {
                        try {
                            Class cls6 = Integer.TYPE;
                            Class cls7 = Boolean.TYPE;
                            Method declaredMethod3 = cls3.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls6, cls7, Configuration.class, Configuration.class, cls7, cls7);
                            declaredMethod3.setAccessible(true);
                            method = declaredMethod3;
                        } catch (Throwable unused6) {
                        }
                    }
                }
                f22685f = method;
            }
            declaredMethod2 = null;
            f22684e = declaredMethod2;
            cls3 = f22680a;
            i11 = Build.VERSION.SDK_INT;
            if (i11 != 26) {
                if (cls3 != null) {
                    Class cls8 = Integer.TYPE;
                    Class cls9 = Boolean.TYPE;
                    Method declaredMethod4 = cls3.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls8, cls9, Configuration.class, Configuration.class, cls9, cls9);
                    declaredMethod4.setAccessible(true);
                    method = declaredMethod4;
                }
            } else if (cls3 != null) {
                Class cls10 = Integer.TYPE;
                Class cls11 = Boolean.TYPE;
                Method declaredMethod5 = cls3.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls10, cls11, Configuration.class, Configuration.class, cls11, cls11);
                declaredMethod5.setAccessible(true);
                method = declaredMethod5;
            }
            f22685f = method;
        }
        declaredMethod = null;
        f22683d = declaredMethod;
        cls2 = f22680a;
        if (cls2 == null) {
            declaredMethod2 = cls2.getDeclaredMethod("performStopActivity", IBinder.class, cls5);
            declaredMethod2.setAccessible(true);
            f22684e = declaredMethod2;
            cls3 = f22680a;
            i11 = Build.VERSION.SDK_INT;
            if (i11 != 26) {
                if (cls3 != null) {
                    Class cls12 = Integer.TYPE;
                    Class cls13 = Boolean.TYPE;
                    Method declaredMethod6 = cls3.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls12, cls13, Configuration.class, Configuration.class, cls13, cls13);
                    declaredMethod6.setAccessible(true);
                    method = declaredMethod6;
                }
            } else if (cls3 != null) {
                Class cls14 = Integer.TYPE;
                Class cls15 = Boolean.TYPE;
                Method declaredMethod7 = cls3.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls14, cls15, Configuration.class, Configuration.class, cls15, cls15);
                declaredMethod7.setAccessible(true);
                method = declaredMethod7;
            }
            f22685f = method;
        }
        declaredMethod2 = null;
        f22684e = declaredMethod2;
        cls3 = f22680a;
        i11 = Build.VERSION.SDK_INT;
        if (i11 != 26) {
            if (cls3 != null) {
                Class cls16 = Integer.TYPE;
                Class cls17 = Boolean.TYPE;
                Method declaredMethod8 = cls3.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls16, cls17, Configuration.class, Configuration.class, cls17, cls17);
                declaredMethod8.setAccessible(true);
                method = declaredMethod8;
            }
        } else if (cls3 != null) {
            Class cls18 = Integer.TYPE;
            Class cls19 = Boolean.TYPE;
            Method declaredMethod9 = cls3.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls18, cls19, Configuration.class, Configuration.class, cls19, cls19);
            declaredMethod9.setAccessible(true);
            method = declaredMethod9;
        }
        f22685f = method;
    }
}
