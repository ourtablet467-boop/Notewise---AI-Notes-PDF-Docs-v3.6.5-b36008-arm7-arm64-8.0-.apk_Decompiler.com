package r70;

import java.lang.annotation.Annotation;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import na.sc;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okhttp3.ResponseBody$Companion$asResponseBody$1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Type[] f37829a = new Type[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f37830b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Constructor f37831c;

    public static final Object b(d dVar, t40.c frame) {
        n50.n nVar = new n50.n(1, oa.w0.b(frame));
        nVar.s();
        nVar.v(new u(dVar, 0));
        dVar.b(new i0.j(nVar, 26));
        Object objR = nVar.r();
        if (objR == u40.a.f40975b) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR;
    }

    public static final Object c(d dVar, t40.c frame) {
        n50.n nVar = new n50.n(1, oa.w0.b(frame));
        nVar.s();
        nVar.v(new u(dVar, 1));
        dVar.b(new v(nVar));
        Object objR = nVar.r();
        if (objR == u40.a.f40975b) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR;
    }

    public static ResponseBody$Companion$asResponseBody$1 d(ResponseBody responseBody) {
        l60.h content = new l60.h();
        responseBody.w().R0(content);
        MediaType mediaTypeU = responseBody.u();
        long jT = responseBody.t();
        ResponseBody.f32830c.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(content, "<this>");
        return new ResponseBody$Companion$asResponseBody$1(mediaTypeU, jT, content);
    }

    public static void e(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException();
        }
    }

    public static boolean f(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return f(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static Type g(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i11 = 0; i11 < length; i11++) {
                Class<?> cls3 = interfaces[i11];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i11];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return g(cls.getGenericInterfaces()[i11], interfaces[i11], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return g(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static Type h(int i11, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i11 >= 0 && i11 < actualTypeArguments.length) {
            Type type = actualTypeArguments[i11];
            return type instanceof WildcardType ? ((WildcardType) type).getUpperBounds()[0] : type;
        }
        StringBuilder sbM = a2.b.m(i11, "Index ", " not in range [0,");
        sbM.append(actualTypeArguments.length);
        sbM.append(") for ");
        sbM.append(parameterizedType);
        throw new IllegalArgumentException(sbM.toString());
    }

    public static Class i(Type type) {
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            throw new IllegalArgumentException();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) i(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return i(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + type.getClass().getName());
    }

    public static Type j(Type type, Class cls) {
        if (Map.class.isAssignableFrom(cls)) {
            return q(type, cls, g(type, cls, Map.class));
        }
        throw new IllegalArgumentException();
    }

    public static boolean k(Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (type instanceof ParameterizedType) {
            for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
                if (k(type2)) {
                    return true;
                }
            }
            return false;
        }
        if (type instanceof GenericArrayType) {
            return k(((GenericArrayType) type).getGenericComponentType());
        }
        if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
            return true;
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    public static Object l(Method method, Class cls, Object obj, Object[] objArr) throws NoSuchMethodException {
        Constructor declaredConstructor = f37831c;
        if (declaredConstructor == null) {
            declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            f37831c = declaredConstructor;
        }
        return ((MethodHandles.Lookup) declaredConstructor.newInstance(cls, -1)).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }

    public static boolean m(Annotation[] annotationArr, Class cls) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    public static IllegalArgumentException n(Method method, Exception exc, String str, Object... objArr) {
        StringBuilder sbD = z.d.d(String.format(str, objArr), "\n    for method ");
        sbD.append(method.getDeclaringClass().getSimpleName());
        sbD.append(".");
        sbD.append(method.getName());
        return new IllegalArgumentException(sbD.toString(), exc);
    }

    public static IllegalArgumentException o(Method method, int i11, String str, Object... objArr) {
        return n(method, null, xt.c.e(str, " (", m0.f37868b.d(method, i11), ")"), objArr);
    }

    public static IllegalArgumentException p(Method method, Exception exc, int i11, String str, Object... objArr) {
        return n(method, exc, xt.c.e(str, " (", m0.f37868b.d(method, i11), ")"), objArr);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    public static Type q(Type type, Class cls, Type type2) {
        Type type3;
        WildcardType wildcardType;
        Type typeQ;
        Type type4;
        Type type5 = type2;
        while (true) {
            int i11 = 0;
            if (!(type5 instanceof TypeVariable)) {
                if (type5 instanceof Class) {
                    Class cls2 = (Class) type5;
                    if (cls2.isArray()) {
                        Class<?> componentType = cls2.getComponentType();
                        Type typeQ2 = q(type, cls, componentType);
                        return componentType == typeQ2 ? cls2 : new z0(typeQ2);
                    }
                }
                if (type5 instanceof GenericArrayType) {
                    GenericArrayType genericArrayType = (GenericArrayType) type5;
                    Type genericComponentType = genericArrayType.getGenericComponentType();
                    Type typeQ3 = q(type, cls, genericComponentType);
                    return genericComponentType == typeQ3 ? genericArrayType : new z0(typeQ3);
                }
                if (type5 instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) type5;
                    Type ownerType = parameterizedType.getOwnerType();
                    Type typeQ4 = q(type, cls, ownerType);
                    boolean z5 = typeQ4 != ownerType;
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    int length = actualTypeArguments.length;
                    while (i11 < length) {
                        Type typeQ5 = q(type, cls, actualTypeArguments[i11]);
                        if (typeQ5 != actualTypeArguments[i11]) {
                            if (!z5) {
                                actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                z5 = true;
                            }
                            actualTypeArguments[i11] = typeQ5;
                        }
                        i11++;
                    }
                    return z5 ? new a1(typeQ4, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
                }
                if (type5 instanceof WildcardType) {
                    wildcardType = (WildcardType) type5;
                    Type[] lowerBounds = wildcardType.getLowerBounds();
                    Type[] upperBounds = wildcardType.getUpperBounds();
                    if (lowerBounds.length == 1) {
                        Type typeQ6 = q(type, cls, lowerBounds[0]);
                        if (typeQ6 != lowerBounds[0]) {
                            type3 = type5;
                            type3 = wildcardType;
                            return new b1(new Type[]{Object.class}, new Type[]{typeQ6});
                        }
                    } else if (upperBounds.length == 1 && (typeQ = q(type, cls, upperBounds[0])) != upperBounds[0]) {
                        type3 = type5;
                        type3 = wildcardType;
                        type3 = wildcardType;
                        return new b1(new Type[]{typeQ}, f37829a);
                    }
                }
                type3 = type5;
                type3 = wildcardType;
                type3 = wildcardType;
                type3 = type5;
                type3 = wildcardType;
                type3 = type5;
                type3 = wildcardType;
                type3 = type5;
                return type3;
            }
            TypeVariable typeVariable = (TypeVariable) type5;
            GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
            Class cls3 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
            if (cls3 == null) {
                type4 = typeVariable;
            } else {
                Type typeG = g(type, cls, cls3);
                if (typeG instanceof ParameterizedType) {
                    TypeVariable[] typeParameters = cls3.getTypeParameters();
                    while (true) {
                        if (i11 >= typeParameters.length) {
                            throw new NoSuchElementException();
                        }
                        if (typeVariable.equals(typeParameters[i11])) {
                            type4 = ((ParameterizedType) typeG).getActualTypeArguments()[i11];
                            break;
                        }
                        i11++;
                    }
                } else {
                    type4 = typeVariable;
                }
            }
            if (type4 == typeVariable) {
                return type4;
            }
            type5 = type4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void r(Throwable th2, t40.c cVar) {
        w frame;
        if (cVar instanceof w) {
            frame = (w) cVar;
            int i11 = frame.f37954c;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                frame.f37954c = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                frame = new w(cVar);
            }
        } else {
            frame = new w(cVar);
        }
        Object obj = frame.f37953b;
        u40.a aVar = u40.a.f40975b;
        int i12 = frame.f37954c;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sc.b(obj);
            throw new KotlinNothingValueException();
        }
        sc.b(obj);
        frame.f37954c = 1;
        n50.n0.f29858a.j(frame.getContext(), new x(0, frame, th2));
        Intrinsics.checkNotNullParameter(frame, "frame");
    }

    public static void s(Throwable th2) {
        if (th2 instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th2);
        }
        if (th2 instanceof ThreadDeath) {
            throw ((ThreadDeath) th2);
        }
        if (th2 instanceof LinkageError) {
            throw ((LinkageError) th2);
        }
    }

    public static String t(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public abstract void a(p0 p0Var, Object obj);
}
