package bin.ghost;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Environment;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yygg.note.app.BuildConfig;
import dalvik.system.VMRuntime;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandleInfo;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: bin.ghost.yrf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes8.dex */
public class ApplicationC0127yrf extends Application {
    public static final String URL = "https://github.com/L-JINBIN/ApkSignatureKillerEx";

    /* JADX INFO: renamed from: bin.ghost.yrf$a */
    public class a {
        private boolean override;
    }

    /* JADX INFO: renamed from: bin.ghost.yrf$b */
    public final class b {
        private transient int accessFlags;
        private transient int classFlags;
        private transient ClassLoader classLoader;
        private transient int classSize;
        private transient int clinitThreadId;
        private transient Class componentType;
        private transient short copiedMethodsOffset;
        private transient Object dexCache;
        private transient int dexClassDefIndex;
        private volatile transient int dexTypeIndex;
        private transient Object extData;
        private transient long iFields;
        private transient Object[] ifTable;
        private transient long methods;
        private transient String name;
        private transient int numReferenceInstanceFields;
        private transient int numReferenceStaticFields;
        private transient int objectSize;
        private transient int objectSizeAllocFastPath;
        private transient int primitiveType;
        private transient int referenceInstanceOffsets;
        private transient long sFields;
        private transient int status;
        private transient Class superClass;
        private transient short virtualMethodsOffset;
        private transient Object vtable;
    }

    /* JADX INFO: renamed from: bin.ghost.yrf$c */
    public final class c extends a {
        private int accessFlags;
        private long artMethod;
        private b declaringClass;
        private b declaringClassOfOverriddenMethod;
        private Object[] parameters;
    }

    /* JADX INFO: renamed from: bin.ghost.yrf$d */
    public final class d {
        private final Member member = null;
        private final f handle = null;
    }

    /* JADX INFO: renamed from: bin.ghost.yrf$e */
    public final class e {
        private e(Object... objArr) {
            throw new IllegalStateException("Failed to new a instance");
        }

        private static Object invoke(Object... objArr) {
            throw new IllegalStateException("Failed to invoke the method");
        }
    }

    /* JADX INFO: renamed from: bin.ghost.yrf$f */
    public class f {
        private f cachedSpreadInvoker;
        private MethodType nominalType;
        private final MethodType type = null;
        protected final int handleKind = 0;
        protected final long artFieldOrMethod = 0;
    }

    /* JADX INFO: renamed from: bin.ghost.yrf$g */
    public final class g extends f {
        private final MethodHandleInfo info = null;
    }

    /* JADX INFO: renamed from: bin.ghost.yrf$h */
    public final class h {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static int f3240s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static int f3241t;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f3242i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f3243j;

        private static void a() {
        }

        private static void b() {
        }
    }

    /* JADX INFO: renamed from: bin.ghost.yrf$i */
    public final /* synthetic */ class i {
    }

    /* JADX INFO: renamed from: bin.ghost.yrf$j */
    public final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Unsafe f3244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final long f3245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final long f3246c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final long f3247d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final long f3248e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final HashSet f3249f = new HashSet();

        static {
            try {
                Unsafe unsafe = (Unsafe) Unsafe.class.getDeclaredMethod("getUnsafe", null).invoke(null, null);
                f3244a = unsafe;
                f3245b = unsafe.objectFieldOffset(c.class.getDeclaredField("artMethod"));
                unsafe.objectFieldOffset(c.class.getDeclaredField("declaringClass"));
                long jObjectFieldOffset = unsafe.objectFieldOffset(f.class.getDeclaredField("artFieldOrMethod"));
                unsafe.objectFieldOffset(g.class.getDeclaredField("info"));
                long jObjectFieldOffset2 = unsafe.objectFieldOffset(b.class.getDeclaredField("methods"));
                f3246c = jObjectFieldOffset2;
                long jObjectFieldOffset3 = unsafe.objectFieldOffset(b.class.getDeclaredField("iFields"));
                unsafe.objectFieldOffset(b.class.getDeclaredField("sFields"));
                unsafe.objectFieldOffset(d.class.getDeclaredField("member"));
                Method declaredMethod = h.class.getDeclaredMethod("a", null);
                Method declaredMethod2 = h.class.getDeclaredMethod(com.huawei.hms.feature.dynamic.e.b.f10563a, null);
                declaredMethod.setAccessible(true);
                declaredMethod2.setAccessible(true);
                MethodHandle methodHandleUnreflect = MethodHandles.lookup().unreflect(declaredMethod);
                MethodHandle methodHandleUnreflect2 = MethodHandles.lookup().unreflect(declaredMethod2);
                long j11 = unsafe.getLong(methodHandleUnreflect, jObjectFieldOffset);
                long j12 = unsafe.getLong(methodHandleUnreflect2, jObjectFieldOffset);
                long j13 = unsafe.getLong(h.class, jObjectFieldOffset2);
                long j14 = j12 - j11;
                f3247d = j14;
                f3248e = (j11 - j13) - j14;
                Field declaredField = h.class.getDeclaredField("i");
                Field declaredField2 = h.class.getDeclaredField("j");
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                MethodHandle methodHandleUnreflectGetter = MethodHandles.lookup().unreflectGetter(declaredField);
                MethodHandle methodHandleUnreflectGetter2 = MethodHandles.lookup().unreflectGetter(declaredField2);
                unsafe.getLong(methodHandleUnreflectGetter, jObjectFieldOffset);
                unsafe.getLong(methodHandleUnreflectGetter2, jObjectFieldOffset);
                unsafe.getLong(h.class, jObjectFieldOffset3);
            } catch (ReflectiveOperationException e10) {
                Log.e("HiddenApiBypass", "Initialize error", e10);
                throw new ExceptionInInitializerError(e10);
            }
        }

        public static Object a(Class cls, Object obj, String str, Object... objArr) throws NoSuchMethodException {
            if (obj != null && !cls.isInstance(obj)) {
                throw new IllegalArgumentException("this object is not an instance of the given class");
            }
            Method declaredMethod = e.class.getDeclaredMethod("invoke", Object[].class);
            declaredMethod.setAccessible(true);
            Unsafe unsafe = f3244a;
            long j11 = unsafe.getLong(cls, f3246c);
            if (j11 == 0) {
                throw new NoSuchMethodException("Cannot find matching method");
            }
            int i11 = unsafe.getInt(j11);
            for (int i12 = 0; i12 < i11; i12++) {
                f3244a.putLong(declaredMethod, f3245b, (((long) i12) * f3247d) + j11 + f3248e);
                if (str.equals(declaredMethod.getName())) {
                    Class<?>[] parameterTypes = declaredMethod.getParameterTypes();
                    if (parameterTypes.length == objArr.length) {
                        for (int i13 = 0; i13 < parameterTypes.length; i13++) {
                            if (parameterTypes[i13].isPrimitive()) {
                                Class<?> cls2 = parameterTypes[i13];
                                if ((cls2 != Integer.TYPE || (objArr[i13] instanceof Integer)) && ((cls2 != Byte.TYPE || (objArr[i13] instanceof Byte)) && ((cls2 != Character.TYPE || (objArr[i13] instanceof Character)) && ((cls2 != Boolean.TYPE || (objArr[i13] instanceof Boolean)) && ((cls2 != Double.TYPE || (objArr[i13] instanceof Double)) && ((cls2 != Float.TYPE || (objArr[i13] instanceof Float)) && ((cls2 != Long.TYPE || (objArr[i13] instanceof Long)) && (cls2 != Short.TYPE || (objArr[i13] instanceof Short))))))))) {
                                }
                            } else {
                                Object obj2 = objArr[i13];
                                if (obj2 == null || parameterTypes[i13].isInstance(obj2)) {
                                }
                            }
                        }
                        return declaredMethod.invoke(obj, objArr);
                    }
                    continue;
                }
            }
            throw new NoSuchMethodException("Cannot find matching method");
        }

        public static boolean b(String... strArr) {
            try {
                a(VMRuntime.class, a(VMRuntime.class, null, "getRuntime", new Object[0]), "setHiddenApiExemptions", strArr);
                return true;
            } catch (Throwable th2) {
                Log.w("HiddenApiBypass", "setHiddenApiExemptions", th2);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: bin.ghost.yrf$k */
    public final /* synthetic */ class k {
    }

    /* JADX INFO: renamed from: bin.ghost.yrf$l */
    public final class l implements Parcelable.Creator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Parcelable.Creator f3250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f3251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Signature f3252c;

        public l(Parcelable.Creator creator, String str, Signature signature) {
            this.f3250a = creator;
            this.f3251b = str;
            this.f3252c = signature;
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Signature[] apkContentsSigners;
            PackageInfo packageInfo = (PackageInfo) this.f3250a.createFromParcel(parcel);
            if (packageInfo.packageName.equals(this.f3251b)) {
                Signature[] signatureArr = packageInfo.signatures;
                Signature signature = this.f3252c;
                if (signatureArr != null && signatureArr.length > 0) {
                    signatureArr[0] = signature;
                }
                if (Build.VERSION.SDK_INT >= 28 && packageInfo.signingInfo != null && (apkContentsSigners = packageInfo.signingInfo.getApkContentsSigners()) != null && apkContentsSigners.length > 0) {
                    apkContentsSigners[0] = signature;
                }
            }
            return packageInfo;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i11) {
            return (PackageInfo[]) this.f3250a.newArray(i11);
        }
    }

    static {
        System.loadLibrary("geokar");
        System.loadLibrary("yrf");
        gho.z(true);
        killPM(BuildConfig.APPLICATION_ID, "MIIFiTCCA3GgAwIBAgIVAKeQW3XpjvVnsxH6ZYLEnyk8H9/yMA0GCSqGSIb3DQEBCwUAMHQxCzAJ\nBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRQw\nEgYDVQQKEwtHb29nbGUgSW5jLjEQMA4GA1UECxMHQW5kcm9pZDEQMA4GA1UEAxMHQW5kcm9pZDAg\nFw0yMjA1MTYwOTMwMTFaGA8yMDUyMDUxNjA5MzAxMVowdDELMAkGA1UEBhMCVVMxEzARBgNVBAgT\nCkNhbGlmb3JuaWExFjAUBgNVBAcTDU1vdW50YWluIFZpZXcxFDASBgNVBAoTC0dvb2dsZSBJbmMu\nMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMIICIjANBgkqhkiG9w0BAQEFAAOC\nAg8AMIICCgKCAgEApzDPAtQVLFrIIzZxytmyWb1xBvcthY+rpaTPvJTG62KJ4Rzdc/hHGksobq9J\nVGhk8tT+bi8IP66jc5wDx8c7FJ/KQ8HsGsYLJBlgQ6dRqOBD6EpKWnzemaPCYw2NEOk/qCx1Zqh6\n+qYVV49FhTsmIluf5OoU1eBSLBfdtZaA7t4kxpVvH7qouIq4wv1Q55tZU82NzS9zVC1e3WMW0IPL\no48XRRitugJexslxPbIsFvUIdRh5t7f9MrycWDE25Y8Wy1w1MU+KnwfPnQ/faQ8tfAVfO5I3cN2V\nLD0pKagXuvLIUViAnGAwBDgK+MHh6UUlUEiJfwOcyUeDp5C7Nltp/3QULZirlbJPbNCKBGk/kVRO\nNxgfA60w9GMt+aYiRK1eTdlqw8Bz1UXnNpM7+7VB+S1eF36zjLKeebIRrMEgZ3u+oLrKmMUYr+H/\nUfhp/wMrP+5AX1eB3qvwVUqFULDZu1dlXgd8sHrPjadxroFVIZecS1CkGJzg5+vpyHp4kLE8JEUw\nVjHNxE9BJFHDkUjhnUxCb9qkin8I20MIcblBiM1wdZwIFKI74we0x6iiAGssg1RCdBJ3QP47rJbU\neNJS+l2VtX3IUHUhCLzvFWao/Vy9ZG0DdL41GXrBXIYqRK4qlkyibSvIhmyo5CRS5PGPVz8Cs5Wr\nNLkjIUc2q+qKf18CAwEAAaMQMA4wDAYDVR0TBAUwAwEB/zANBgkqhkiG9w0BAQsFAAOCAgEAHIDv\nnPtLOpJAwrN6Kwsw3cAg/BHtKCwZNjj6NnxRQu5VM1lZwXEPAxJotXKeZ5dFz9eoVvZwF1sRvrkJ\nyBwAoYqAf/2AN0GyXYit0/Q2QTj0aS/QcErFGO2CzdIWMiV9QbD0CBQT1Ng7e2P3b1C4A8egmZrm\nZSUIqyYBFHQE+ZA4UkndCd7cxgHULSrjbUYJeByUI3e32bI74Aqnip4FXObEBDKNRy8/PCjA5uVs\nwu/CKLaCZnpjb2wYW3QGXVFGDgQSCOB+B3DIlpw8jrTEHnlM00bLXn2xqyQeMw/Gr/SVr+Z68p9R\n5AdLPBEZZ79VO6jreMzItQKIaCwvaKiGdFyH6Q76GOucXTmNo6d/ATH4IomvxED1pd9j81MhPUbd\nJ5a9hkP/N5w7+ZZUjqq5D9EuAFAEvYAG2VBcUFu8NeG616f0Cl+wqbl3Zk9sEiUkSIOSo+IG955a\nNbHZ8Dk4ddrsCFU0fFpQgeyc6zTan8ny1kZn6r5Zt93mOJLPtl/wVa6eBKmcSsuHIOTErXF734SW\nd05aFJJBp/VpASCSZr0F8QM/yELiu9VwhVTVuXuNRLgAyfFjQrcY2ZuzIClR32rPDs3EUI1jhAKQ\ncww9J8kq9Pj6cgpmZWHsiDPn2vr9EtQe/4Z3tlHPfX8K7C9plWAcj70x3YHfzYSztCxMB74=\n");
        killOpen(BuildConfig.APPLICATION_ID, "", "", "");
    }

    public static Field a(Class cls, String str) throws NoSuchFieldException {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField;
        } catch (NoSuchFieldException e10) {
            while (true) {
                cls = cls.getSuperclass();
                if (cls == null || cls.equals(Object.class)) {
                    break;
                }
                try {
                    Field declaredField2 = cls.getDeclaredField(str);
                    declaredField2.setAccessible(true);
                    return declaredField2;
                } catch (NoSuchFieldException unused) {
                }
            }
            throw e10;
        }
    }

    public static boolean b(String str, String str2) {
        if (str2.startsWith(AgentHeaderCreator.AGENT_DIVIDER) && str2.endsWith(".apk")) {
            String[] strArrSplit = str2.substring(1).split(AgentHeaderCreator.AGENT_DIVIDER, 6);
            int length = strArrSplit.length;
            if (length == 4 || length == 5) {
                if (strArrSplit[0].equals(RemoteMessageConst.DATA) && strArrSplit[1].equals("app") && strArrSplit[length - 1].equals("base.apk")) {
                    return strArrSplit[length - 2].startsWith(str);
                }
                if (strArrSplit[0].equals("mnt") && strArrSplit[1].equals("asec") && strArrSplit[length - 1].equals("pkg.apk")) {
                    return strArrSplit[length - 2].startsWith(str);
                }
            } else if (length == 3) {
                if (strArrSplit[0].equals(RemoteMessageConst.DATA) && strArrSplit[1].equals("app")) {
                    return strArrSplit[2].startsWith(str);
                }
            } else if (length == 6 && strArrSplit[0].equals("mnt") && strArrSplit[1].equals("expand") && strArrSplit[3].equals("app") && strArrSplit[5].equals("base.apk")) {
                return strArrSplit[4].endsWith(str);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:98:0x011e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x008c, please report this as an issue */
    private static void killOpen(String str, String str2, String str3, String str4) {
        String str5;
        File file;
        if (str2.isEmpty() || str3.isEmpty() || str4.isEmpty()) {
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        str5 = null;
                        break;
                    } else {
                        String[] strArrSplit = line.split("\\s+");
                        str5 = strArrSplit[strArrSplit.length - 1];
                        if (b(str, str5)) {
                            bufferedReader.close();
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
            if (str5 == null) {
                System.err.println("Get apk path failed");
                return;
            }
            File file2 = new File(str5);
            String name = Environment.getExternalStorageDirectory().getName();
            if (name.matches("\\d+")) {
                file = new File("/data/user/" + name + AgentHeaderCreator.AGENT_DIVIDER + str);
                if (!file.canWrite()) {
                    file = new File("/data/data/" + str);
                }
            } else {
                file = new File("/data/data/" + str);
            }
            File file3 = new File(file, str4);
            file3.getParentFile().mkdirs();
            try {
                ZipFile zipFile = new ZipFile(file2);
                try {
                    ZipEntry entry = zipFile.getEntry(str3);
                    if (entry == null) {
                        throw new RuntimeException("Entry not found: " + str3);
                    }
                    if (!file3.exists() || file3.length() != entry.getSize()) {
                        InputStream inputStream = zipFile.getInputStream(entry);
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file3);
                            try {
                                byte[] bArr = new byte[102400];
                                while (true) {
                                    int i11 = inputStream.read(bArr);
                                    if (i11 == -1) {
                                        break;
                                    } else {
                                        fileOutputStream.write(bArr, 0, i11);
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable th4) {
                                            th.addSuppressed(th4);
                                        }
                                    }
                                    throw th;
                                }
                                fileOutputStream.close();
                                inputStream.close();
                            } catch (Throwable th5) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th6) {
                                    th5.addSuppressed(th6);
                                }
                                throw th5;
                            }
                        } catch (Throwable th7) {
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            throw th7;
                        }
                    }
                    zipFile.close();
                    try {
                        System.setProperty("mt.signature.killer.path1", file2.getAbsolutePath());
                        System.setProperty("mt.signature.killer.path2", file3.getAbsolutePath());
                        System.loadLibrary(str2);
                        return;
                    } finally {
                        System.clearProperty("mt.signature.killer.path1");
                        System.clearProperty("mt.signature.killer.path2");
                    }
                } catch (Throwable th8) {
                    try {
                        zipFile.close();
                    } catch (Throwable th9) {
                        th8.addSuppressed(th9);
                    }
                    throw th8;
                }
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
            throw new RuntimeException(e10);
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    private static void killPM(String str, String str2) {
        try {
            a(PackageInfo.class, "CREATOR").set(null, new l(PackageInfo.CREATOR, str, new Signature(Base64.decode(str2, 0))));
            if (Build.VERSION.SDK_INT >= 28) {
                HashSet hashSet = j.f3249f;
                hashSet.addAll(Arrays.asList("Landroid/os/Parcel;", "Landroid/content/pm", "Landroid/app"));
                String[] strArr = new String[hashSet.size()];
                hashSet.toArray(strArr);
                j.b(strArr);
            }
            try {
                Object obj = a(PackageManager.class, "sPackageInfoCache").get(null);
                obj.getClass().getMethod("clear", null).invoke(obj, null);
            } catch (Throwable unused) {
            }
            try {
                ((Map) a(Parcel.class, "mCreators").get(null)).clear();
            } catch (Throwable unused2) {
            }
            try {
                ((Map) a(Parcel.class, "sPairedCreators").get(null)).clear();
            } catch (Throwable unused3) {
            }
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }
}
