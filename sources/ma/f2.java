package ma;

import com.google.android.gms.internal.mlkit_vision_digital_ink_common.zzck;
import com.huawei.hms.network.embedded.c4;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0 f28740a;

    static {
        t0 d2Var;
        try {
            d2Var = new e2();
        } catch (ReflectiveOperationException unused) {
            d2Var = new d2();
        }
        f28740a = d2Var;
    }

    public static String a(Constructor constructor) {
        StringBuilder sb2 = new StringBuilder(constructor.getDeclaringClass().getName());
        f(constructor, sb2);
        return sb2.toString();
    }

    public static String b(Field field) {
        return xt.c.d(field.getDeclaringClass().getName(), "#", field.getName());
    }

    public static String c(AccessibleObject accessibleObject, boolean z5) {
        String strL;
        if (accessibleObject instanceof Field) {
            strL = df.f.l("field '", b((Field) accessibleObject), "'");
        } else if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            StringBuilder sb2 = new StringBuilder(method.getName());
            f(method, sb2);
            strL = n2.q.j("method '", method.getDeclaringClass().getName(), "#", sb2.toString(), "'");
        } else {
            strL = accessibleObject instanceof Constructor ? df.f.l("constructor '", a((Constructor) accessibleObject), "'") : "<unknown AccessibleObject> ".concat(String.valueOf(accessibleObject.toString()));
        }
        if (z5 && Character.isLowerCase(strL.charAt(0))) {
            strL = Character.toUpperCase(strL.charAt(0)) + strL.substring(1);
        }
        return strL;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void d(AccessibleObject accessibleObject) {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e10) {
            throw new zzck(k2.a.W("Failed making ", c(accessibleObject, false), " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type.", e(e10)), e10);
        }
    }

    public static String e(Exception exc) {
        if (!exc.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException")) {
            return "";
        }
        String message = exc.getMessage();
        return "\nSee ".concat("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat((message == null || !message.contains("to module com.google.gson")) ? "reflection-inaccessible" : "reflection-inaccessible-to-module-gson"));
    }

    public static void f(AccessibleObject accessibleObject, StringBuilder sb2) {
        sb2.append(c4.k);
        Class<?>[] parameterTypes = accessibleObject instanceof Method ? ((Method) accessibleObject).getParameterTypes() : ((Constructor) accessibleObject).getParameterTypes();
        for (int i11 = 0; i11 < parameterTypes.length; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(parameterTypes[i11].getSimpleName());
        }
        sb2.append(c4.f11940l);
    }
}
