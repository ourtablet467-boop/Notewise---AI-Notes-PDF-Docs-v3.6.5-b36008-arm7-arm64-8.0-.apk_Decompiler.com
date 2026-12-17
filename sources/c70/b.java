package c70;

import b8.r;
import com.revenuecat.purchases.strings.TTnD.CqsJUZKtUNme;
import e70.c;
import e70.d;
import io.ably.lib.platform.Oq.tgIawRYiTG;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.ILoggerFactory;
import org.slf4j.impl.StaticLoggerBinder;
import p6.e;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile int f4153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f4154b = new r(3);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f4155c = new e(9);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f4156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f4157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f4158f;

    static {
        String property;
        try {
            property = System.getProperty("slf4j.detectLoggerNameMismatch");
        } catch (SecurityException unused) {
            property = null;
        }
        f4156d = property == null ? false : property.equalsIgnoreCase("true");
        f4157e = new String[]{"1.6", "1.7"};
        f4158f = "org/slf4j/impl/StaticLoggerBinder.class";
    }

    public static LinkedHashSet b() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = b.class.getClassLoader();
            String str = f4158f;
            Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources(str) : classLoader.getResources(str);
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
            return linkedHashSet;
        } catch (IOException e10) {
            System.err.println("Error getting resources from path");
            System.err.println("Reported exception:");
            e10.printStackTrace();
            return linkedHashSet;
        }
    }

    public static void c() {
        r rVar = f4154b;
        synchronized (rVar) {
            try {
                rVar.f2558d = true;
                ArrayList arrayList = new ArrayList(((HashMap) rVar.f2559e).values());
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    e70.b bVar = (e70.b) obj;
                    bVar.f17937c = f(bVar.f17936b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static ILoggerFactory d() {
        if (f4153a == 0) {
            synchronized (b.class) {
                try {
                    if (f4153a == 0) {
                        f4153a = 1;
                        a();
                        if (f4153a == 3) {
                            k();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        int i11 = f4153a;
        if (i11 == 1) {
            return f4154b;
        }
        if (i11 == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory could not be successfully initialized. See also http://www.slf4j.org/codes.html#unsuccessfulInit");
        }
        if (i11 == 3) {
            return StaticLoggerBinder.getSingleton().getLoggerFactory();
        }
        if (i11 == 4) {
            return f4155c;
        }
        throw new IllegalStateException("Unreachable code");
    }

    public static a e(Class cls) {
        int i11;
        a aVarF = f(cls.getName());
        if (f4156d) {
            c cVar = d.f17943a;
            Class cls2 = null;
            if (cVar == null) {
                if (d.f17944b) {
                    cVar = null;
                } else {
                    try {
                        cVar = new c();
                    } catch (SecurityException unused) {
                        cVar = null;
                    }
                    d.f17943a = cVar;
                    d.f17944b = true;
                }
            }
            if (cVar != null) {
                Class[] classContext = cVar.getClassContext();
                String name = d.class.getName();
                int i12 = 0;
                while (i12 < classContext.length && !name.equals(classContext[i12].getName())) {
                    i12++;
                }
                if (i12 >= classContext.length || (i11 = i12 + 2) >= classContext.length) {
                    throw new IllegalStateException("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
                }
                cls2 = classContext[i11];
            }
            if (cls2 != null && !cls2.isAssignableFrom(cls)) {
                d.a("Detected logger name mismatch. Given name: \"" + aVarF.getName() + "\"; computed name: \"" + cls2.getName() + "\".");
                d.a("See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
            }
        }
        return aVarF;
    }

    public static a f(String str) {
        return d().i(str);
    }

    public static boolean g() {
        String property;
        try {
            property = System.getProperty("java.vendor.url");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return false;
        }
        return property.toLowerCase().contains("android");
    }

    public static void h() {
        LinkedBlockingQueue linkedBlockingQueue = (LinkedBlockingQueue) f4154b.f2557c;
        int size = linkedBlockingQueue.size();
        ArrayList arrayList = new ArrayList(128);
        int i11 = 0;
        while (linkedBlockingQueue.drainTo(arrayList, 128) != 0) {
            int size2 = arrayList.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj = arrayList.get(i12);
                i12++;
                d70.a aVar = (d70.a) obj;
                if (aVar != null) {
                    e70.b bVar = aVar.f16651a;
                    String str = bVar.f17936b;
                    if (bVar.f17937c == null) {
                        throw new IllegalStateException("Delegate logger cannot be null at this state.");
                    }
                    if (!(bVar.f17937c instanceof e70.a)) {
                        if (!bVar.b()) {
                            d.a(str);
                        } else if (bVar.b()) {
                            try {
                                bVar.f17939e.invoke(bVar.f17937c, aVar);
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
                            }
                        }
                    }
                }
                int i13 = i11 + 1;
                if (i11 == 0) {
                    if (aVar.f16651a.b()) {
                        d.a("A number (" + size + ") of logging calls during the initialization phase have been intercepted and are");
                        d.a("now being replayed. These are subject to the filtering rules of the underlying logging system.");
                        d.a("See also http://www.slf4j.org/codes.html#replay");
                    } else if (!(aVar.f16651a.f17937c instanceof e70.a)) {
                        d.a("The following set of substitute loggers may have been accessed");
                        d.a("during the initialization phase. Logging calls during this");
                        d.a("phase were not honored. However, subsequent logging calls to these");
                        d.a("loggers will work as normally expected.");
                        d.a("See also http://www.slf4j.org/codes.html#substituteLogger");
                    }
                }
                i11 = i13;
            }
            arrayList.clear();
        }
    }

    public static void i(LinkedHashSet linkedHashSet) {
        if (linkedHashSet == null || linkedHashSet.size() <= 1) {
            return;
        }
        d.a("Actual binding is of type [" + StaticLoggerBinder.getSingleton().getLoggerFactoryClassStr() + "]");
    }

    public static void j(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.size() > 1) {
            d.a("Class path contains multiple SLF4J bindings.");
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                d.a("Found binding in [" + ((URL) it.next()) + "]");
            }
            d.a("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    public static final void a() {
        LinkedHashSet linkedHashSetB;
        String str = CqsJUZKtUNme.mzOe;
        try {
            if (g()) {
                linkedHashSetB = null;
            } else {
                linkedHashSetB = b();
                j(linkedHashSetB);
            }
            StaticLoggerBinder.getSingleton();
            f4153a = 3;
            i(linkedHashSetB);
            c();
            h();
            r rVar = f4154b;
            ((HashMap) rVar.f2559e).clear();
            ((LinkedBlockingQueue) rVar.f2557c).clear();
        } catch (Exception e10) {
            f4153a = 2;
            System.err.println("Failed to instantiate SLF4J LoggerFactory");
            System.err.println(str);
            e10.printStackTrace();
            throw new IllegalStateException("Unexpected initialization failure", e10);
        } catch (NoClassDefFoundError e11) {
            String message = e11.getMessage();
            if (message == null || !(message.contains("org/slf4j/impl/StaticLoggerBinder") || message.contains("org.slf4j.impl.StaticLoggerBinder"))) {
                f4153a = 2;
                System.err.println("Failed to instantiate SLF4J LoggerFactory");
                System.err.println(str);
                e11.printStackTrace();
                throw e11;
            }
            f4153a = 4;
            d.a("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
            d.a("Defaulting to no-operation (NOP) logger implementation");
            d.a("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
        } catch (NoSuchMethodError e12) {
            String message2 = e12.getMessage();
            if (message2 != null && message2.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()")) {
                f4153a = 2;
                d.a("slf4j-api 1.6.x (or later) is incompatible with this binding.");
                d.a("Your binding is version 1.5.5 or earlier.");
                d.a("Upgrade your binding to version 1.6.x.");
            }
            throw e12;
        }
    }

    public static final void k() {
        try {
            String str = StaticLoggerBinder.REQUESTED_API_VERSION;
            boolean z5 = false;
            for (String str2 : f4157e) {
                if (str.startsWith(str2)) {
                    z5 = true;
                }
            }
            if (z5) {
                return;
            }
            d.a("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(f4157e).toString());
            d.a("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th2) {
            System.err.println(tgIawRYiTG.XZahKw);
            System.err.println("Reported exception:");
            th2.printStackTrace();
        }
    }
}
