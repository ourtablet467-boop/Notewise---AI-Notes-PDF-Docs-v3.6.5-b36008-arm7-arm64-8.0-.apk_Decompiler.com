package m0;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import es.wMBu.UeRcSHE;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import na.xa;
import na.ya;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public class f extends xa {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Class f28199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Constructor f28200i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Method f28201j;
    public static Method k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f28202l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f28203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Constructor f28204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f28205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f28206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f28207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Method f28208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Method f28209g;

    public f() throws NoSuchMethodException {
        Method methodL;
        Constructor<?> constructor;
        Method methodK;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodK = k(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodL = l(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            methodL = null;
            constructor = null;
            methodK = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f28203a = cls;
        this.f28204b = constructor;
        this.f28205c = methodK;
        this.f28206d = method;
        this.f28207e = method2;
        this.f28208f = method3;
        this.f28209g = methodL;
    }

    public static boolean g(Object obj, String str, int i11, boolean z5) throws NoSuchMethodException {
        j();
        try {
            return ((Boolean) f28201j.invoke(obj, str, Integer.valueOf(i11), Boolean.valueOf(z5))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static Method k(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    @Override // na.xa
    public final Typeface a(Context context, l0.e eVar, Resources resources, int i11) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        if (this.f28205c != null) {
            try {
                objNewInstance = this.f28204b.newInstance(null);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                objNewInstance = null;
            }
            if (objNewInstance != null) {
                l0.f[] fVarArr = eVar.f26864a;
                int length = fVarArr.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        if (!i(objNewInstance)) {
                            break;
                        }
                        return h(objNewInstance);
                    }
                    l0.f fVar = fVarArr[i12];
                    Context context2 = context;
                    if (f(context2, objNewInstance, fVar.f26865a, fVar.f26869e, fVar.f26866b, fVar.f26867c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(fVar.f26868d))) {
                        i12++;
                        context = context2;
                    } else {
                        try {
                            this.f28208f.invoke(objNewInstance, null);
                            break;
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                        }
                    }
                }
            }
            return null;
        }
        j();
        try {
            Object objNewInstance2 = f28200i.newInstance(null);
            for (l0.f fVar2 : eVar.f26864a) {
                File fileC = ya.c(context);
                if (fileC == null) {
                    return null;
                }
                try {
                    if (!ya.b(fileC, resources, fVar2.f26870f) || !g(objNewInstance2, fileC.getPath(), fVar2.f26866b, fVar2.f26867c)) {
                        return null;
                    }
                    fileC.delete();
                } catch (RuntimeException unused3) {
                } finally {
                    fileC.delete();
                }
            }
            j();
            try {
                Object objNewInstance3 = Array.newInstance((Class<?>) f28199h, 1);
                Array.set(objNewInstance3, 0, objNewInstance2);
                return (Typeface) k.invoke(null, objNewInstance3);
            } catch (IllegalAccessException | InvocationTargetException e10) {
                throw new RuntimeException(e10);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // na.xa
    public final Typeface b(Context context, s0.h[] hVarArr, int i11) throws IOException {
        Object objNewInstance;
        Typeface typefaceH;
        boolean zBooleanValue;
        if (hVarArr.length >= 1) {
            try {
                if (this.f28205c != null) {
                    HashMap map = new HashMap();
                    for (s0.h hVar : hVarArr) {
                        if (hVar.f38513e == 0) {
                            Uri uri = hVar.f38509a;
                            if (!map.containsKey(uri)) {
                                map.put(uri, ya.d(context, uri));
                            }
                        }
                    }
                    Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                    try {
                        objNewInstance = this.f28204b.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        objNewInstance = null;
                    }
                    if (objNewInstance != null) {
                        int length = hVarArr.length;
                        int i12 = 0;
                        boolean z5 = false;
                        while (true) {
                            Method method = this.f28208f;
                            if (i12 >= length) {
                                if (!z5) {
                                    method.invoke(objNewInstance, null);
                                    break;
                                }
                                if (!i(objNewInstance) || (typefaceH = h(objNewInstance)) == null) {
                                    break;
                                    break;
                                }
                                return Typeface.create(typefaceH, i11);
                            }
                            s0.h hVar2 = hVarArr[i12];
                            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(hVar2.f38509a);
                            if (byteBuffer != null) {
                                try {
                                    zBooleanValue = ((Boolean) this.f28206d.invoke(objNewInstance, byteBuffer, Integer.valueOf(hVar2.f38510b), null, Integer.valueOf(hVar2.f38511c), Integer.valueOf(hVar2.f38512d ? 1 : 0))).booleanValue();
                                } catch (IllegalAccessException | InvocationTargetException unused2) {
                                    zBooleanValue = false;
                                }
                                if (!zBooleanValue) {
                                    method.invoke(objNewInstance, null);
                                    break;
                                }
                                z5 = true;
                            }
                            i12++;
                            z5 = z5;
                        }
                    }
                } else {
                    s0.h hVarE = e(hVarArr, i11);
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(hVarE.f38509a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(hVarE.f38511c).setItalic(hVarE.f38512d).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } catch (Throwable th2) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
            }
        }
        return null;
    }

    @Override // na.xa
    public final Typeface d(Context context, Resources resources, int i11, String str, int i12) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        if (this.f28205c == null) {
            return super.d(context, resources, i11, str, i12);
        }
        try {
            objNewInstance = this.f28204b.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            if (!f(context, objNewInstance, str, 0, -1, -1, null)) {
                try {
                    this.f28208f.invoke(objNewInstance, null);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            } else if (i(objNewInstance)) {
                return h(objNewInstance);
            }
        }
        return null;
    }

    public final boolean f(Context context, Object obj, String str, int i11, int i12, int i13, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f28205c.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface h(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f28203a, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f28209g.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean i(Object obj) {
        try {
            return ((Boolean) this.f28207e.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Method l(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    public static void j() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f28202l) {
            return;
        }
        f28202l = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName(UeRcSHE.GphMFKfWEdaoDx);
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            method = null;
            cls = null;
            method2 = null;
        }
        f28200i = constructor;
        f28199h = cls;
        f28201j = method2;
        k = method;
    }
}
