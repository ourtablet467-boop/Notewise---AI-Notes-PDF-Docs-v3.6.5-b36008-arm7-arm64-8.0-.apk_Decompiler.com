package ma;

import com.onesignal.inAppMessages.internal.prompt.impl.zGo.sFYok;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Type[] f29064a = new Type[0];

    public static Object A(int i11) {
        if (i11 < 2 || i11 > 1073741824 || Integer.highestOneBit(i11) != i11) {
            throw new IllegalArgumentException(n2.q.g(i11, "must be power of 2 between 2^1 and 2^30: "));
        }
        if (i11 <= 256) {
            return new byte[i11];
        }
        return i11 <= 65536 ? new short[i11] : new int[i11];
    }

    public static String E(int i11, int i12, String str) {
        if (i11 < 0) {
            return e("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return e("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IllegalArgumentException(n2.q.g(i12, "negative size: "));
    }

    public static void F(int i11, int i12, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i11] = (byte) i12;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i11] = (short) i12;
        } else {
            ((int[]) obj)[i11] = i12;
        }
    }

    public static void H(Type type) {
        boolean z5 = true;
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            z5 = false;
        }
        k(z5);
    }

    public static boolean I(Type type, Type type2) {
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
            return Objects.equals(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return I(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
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
        return Objects.equals(typeVariable.getGenericDeclaration(), typeVariable2.getGenericDeclaration()) && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static Type J(Type type, Class cls, Class cls2) {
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
                    return J(cls.getGenericInterfaces()[i11], interfaces[i11], cls2);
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
                    return J(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x0094 A[EDGE_INSN: B:44:0x0094->B:78:0x013f BREAK  A[LOOP:0: B:3:0x0002->B:87:?]] */
    /* JADX WARN: Code duplicated, block: B:45:0x009b  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d8 A[EDGE_INSN: B:57:0x00d8->B:78:0x013f BREAK  A[LOOP:0: B:3:0x0002->B:87:?]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:66:0x0103  */
    /* JADX WARN: Code duplicated, block: B:67:0x010a  */
    /* JADX WARN: Code duplicated, block: B:69:0x011b  */
    /* JADX WARN: Code duplicated, block: B:75:0x012c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0133  */
    /* JADX WARN: Code duplicated, block: B:91:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v10, types: [ma.p0] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.lang.reflect.Type[]] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v3, types: [ma.s0] */
    /* JADX WARN: Type inference failed for: r12v4, types: [ma.s0] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r12v6, types: [ma.q0] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r12v8, types: [ma.p0] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static Type K(Type type, Class cls, Type type2, HashMap map) {
        Type[] lowerBounds;
        Type[] upperBounds;
        Type typeK;
        Type[] upperBounds2;
        Type typeK2;
        Type[] lowerBounds2;
        Type typeK3;
        boolean zEquals;
        int length;
        Type[] typeArr;
        boolean z5;
        Type typeK4;
        Type genericComponentType;
        Type typeK5;
        TypeVariable typeVariable;
        TypeVariable typeVariable2 = null;
        do {
            int i11 = 0;
            if (!(type2 instanceof TypeVariable)) {
                if (!(type2 instanceof Class)) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1) {
                                    break;
                                }
                                if (typeK instanceof WildcardType) {
                                    upperBounds2 = ((WildcardType) typeK).getUpperBounds();
                                } else {
                                    upperBounds2 = new Type[]{typeK};
                                }
                                type2 = new s0(upperBounds2, f29064a);
                                break;
                            }
                            typeK2 = K(type, cls, lowerBounds[0], map);
                            if (typeK2 != lowerBounds[0]) {
                                break;
                            }
                            if (typeK2 instanceof WildcardType) {
                                lowerBounds2 = ((WildcardType) typeK2).getLowerBounds();
                            } else {
                                lowerBounds2 = new Type[]{typeK2};
                            }
                            type2 = new s0(new Type[]{Object.class}, lowerBounds2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType = type2.getOwnerType();
                        typeK3 = K(type, cls, ownerType, map);
                        zEquals = Objects.equals(typeK3, ownerType);
                        Type[] actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        typeArr = actualTypeArguments;
                        z5 = false;
                        while (i11 < length) {
                            typeK4 = K(type, cls, typeArr[i11], map);
                            if (Objects.equals(typeK4, typeArr[i11])) {
                                if (!z5) {
                                    typeArr = (Type[]) typeArr.clone();
                                }
                                typeArr[i11] = typeK4;
                                z5 = true;
                            }
                            i11++;
                        }
                        if (zEquals) {
                            type2 = new q0(typeK3, (Class) type2.getRawType(), typeArr);
                            break;
                        }
                        type2 = new q0(typeK3, (Class) type2.getRawType(), typeArr);
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeK5 = K(type, cls, genericComponentType, map);
                    if (Objects.equals(genericComponentType, typeK5)) {
                        type2 = new p0(typeK5);
                        break;
                    }
                    break;
                }
                Class cls2 = (Class) type2;
                if (!cls2.isArray()) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1 && (typeK = K(type, cls, upperBounds[0], map)) != upperBounds[0]) {
                                    if (typeK instanceof WildcardType) {
                                        upperBounds2 = ((WildcardType) typeK).getUpperBounds();
                                    } else {
                                        upperBounds2 = new Type[]{typeK};
                                    }
                                    type2 = new s0(upperBounds2, f29064a);
                                    break;
                                }
                                break;
                                break;
                            }
                            typeK2 = K(type, cls, lowerBounds[0], map);
                            if (typeK2 != lowerBounds[0]) {
                                break;
                            }
                            if (typeK2 instanceof WildcardType) {
                                lowerBounds2 = ((WildcardType) typeK2).getLowerBounds();
                            } else {
                                lowerBounds2 = new Type[]{typeK2};
                            }
                            type2 = new s0(new Type[]{Object.class}, lowerBounds2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType2 = type2.getOwnerType();
                        typeK3 = K(type, cls, ownerType2, map);
                        zEquals = Objects.equals(typeK3, ownerType2);
                        Type[] actualTypeArguments2 = type2.getActualTypeArguments();
                        length = actualTypeArguments2.length;
                        typeArr = actualTypeArguments2;
                        z5 = false;
                        while (i11 < length) {
                            typeK4 = K(type, cls, typeArr[i11], map);
                            if (Objects.equals(typeK4, typeArr[i11])) {
                                if (!z5) {
                                    typeArr = (Type[]) typeArr.clone();
                                }
                                typeArr[i11] = typeK4;
                                z5 = true;
                            }
                            i11++;
                        }
                        if (zEquals && !z5) {
                            break;
                        }
                        type2 = new q0(typeK3, (Class) type2.getRawType(), typeArr);
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeK5 = K(type, cls, genericComponentType, map);
                    if (Objects.equals(genericComponentType, typeK5)) {
                        break;
                    }
                    type2 = new p0(typeK5);
                    break;
                }
                Class<?> componentType = cls2.getComponentType();
                Type typeK6 = K(type, cls, componentType, map);
                if (!Objects.equals(componentType, typeK6)) {
                    type2 = new p0(typeK6);
                    break;
                }
                type2 = cls2;
                break;
            }
            typeVariable = (TypeVariable) type2;
            Type type3 = (Type) map.get(typeVariable);
            Class cls3 = Void.TYPE;
            if (type3 != null) {
                return type3 == cls3 ? type2 : type3;
            }
            map.put(typeVariable, cls3);
            if (typeVariable2 == null) {
                typeVariable2 = typeVariable;
            }
            GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
            Class cls4 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
            if (cls4 == null) {
                type2 = typeVariable;
            } else {
                Type typeJ = J(type, cls, cls4);
                if (typeJ instanceof ParameterizedType) {
                    TypeVariable[] typeParameters = cls4.getTypeParameters();
                    int length2 = typeParameters.length;
                    while (true) {
                        if (i11 >= length2) {
                            throw new NoSuchElementException();
                        }
                        if (typeVariable.equals(typeParameters[i11])) {
                            type2 = ((ParameterizedType) typeJ).getActualTypeArguments()[i11];
                            break;
                        }
                        i11++;
                    }
                } else {
                    type2 = typeVariable;
                }
            }
        } while (type2 != typeVariable);
        if (typeVariable2 != null) {
            map.put(typeVariable2, type2);
        }
        return type2;
    }

    public static /* bridge */ /* synthetic */ String L(char c8) {
        char[] cArr = new char[6];
        int i11 = 0;
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        int i12 = c8;
        while (i11 < 4) {
            cArr[5 - i11] = "0123456789ABCDEF".charAt(i12 & 15);
            i11++;
            i12 >>= 4;
        }
        return String.copyValueOf(cArr);
    }

    public static h1 M(int i11, BitSet bitSet, String str) {
        int i12;
        if (i11 == 0) {
            return r2.f29047c;
        }
        if (i11 == 1) {
            return new z1((char) bitSet.nextSetBit(0));
        }
        int i13 = 2;
        if (i11 == 2) {
            char cNextSetBit = (char) bitSet.nextSetBit(0);
            return new t1(cNextSetBit, (char) bitSet.nextSetBit(cNextSetBit + 1), 1);
        }
        int length = bitSet.length();
        if (i11 > 1023 || length <= i11 * 64) {
            return new r0(bitSet, str);
        }
        int iCardinality = bitSet.cardinality();
        boolean z5 = bitSet.get(0);
        if (iCardinality != 1) {
            int iHighestOneBit = Integer.highestOneBit(iCardinality - 1);
            i13 = iHighestOneBit + iHighestOneBit;
            while (((double) i13) * 0.5d < iCardinality) {
                i13 += i13;
            }
        }
        char[] cArr = new char[i13];
        int i14 = i13 - 1;
        int iNextSetBit = bitSet.nextSetBit(0);
        long j11 = 0;
        while (iNextSetBit != -1) {
            long j12 = (1 << iNextSetBit) | j11;
            int iRotateLeft = Integer.rotateLeft((-862048943) * iNextSetBit, 15) * 461845907;
            while (true) {
                i12 = iRotateLeft & i14;
                if (cArr[i12] == 0) {
                    break;
                }
                iRotateLeft = i12 + 1;
            }
            cArr[i12] = (char) iNextSetBit;
            iNextSetBit = bitSet.nextSetBit(iNextSetBit + 1);
            j11 = j12;
        }
        return new s2(cArr, j11, z5, str);
    }

    public static int a(int i11) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i11) * (-862048943)), 15)) * 461845907);
    }

    public static /* synthetic */ String c(int i11) {
        switch (i11) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case 9:
                return "NULL";
            default:
                return "END_DOCUMENT";
        }
    }

    public static String d(String str) {
        int length = str.length();
        int i11 = 0;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i11 < length) {
                    char c8 = charArray[i11];
                    if (c8 >= 'A' && c8 <= 'Z') {
                        charArray[i11] = (char) (c8 ^ ' ');
                    }
                    i11++;
                }
                return String.valueOf(charArray);
            }
            i11++;
        }
        return str;
    }

    public static String e(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String strJ;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            length = objArr.length;
            if (i12 >= length) {
                break;
            }
            Object obj = objArr[i12];
            if (obj == null) {
                strJ = "null";
            } else {
                try {
                    strJ = obj.toString();
                } catch (Exception e10) {
                    String strD = xt.c.d(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strD), (Throwable) e10);
                    strJ = n2.q.j("<", strD, " threw ", e10.getClass().getName(), ">");
                }
            }
            objArr[i12] = strJ;
            i12++;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + (length * 16));
        int i13 = 0;
        while (true) {
            length2 = objArr.length;
            if (i11 >= length2 || (iIndexOf = str.indexOf("%s", i13)) == -1) {
                break;
            }
            sb2.append((CharSequence) str, i13, iIndexOf);
            sb2.append(objArr[i11]);
            i11++;
            i13 = iIndexOf + 2;
        }
        sb2.append((CharSequence) str, i13, str.length());
        if (i11 < length2) {
            sb2.append(" [");
            sb2.append(objArr[i11]);
            for (int i14 = i11 + 1; i14 < objArr.length; i14++) {
                sb2.append(", ");
                sb2.append(objArr[i14]);
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    public static BigDecimal g(String str) {
        x(str);
        BigDecimal bigDecimal = new BigDecimal(str);
        if (Math.abs(bigDecimal.scale()) < 10000) {
            return bigDecimal;
        }
        throw new NumberFormatException("Number has unsupported scale: ".concat(str));
    }

    public static void h(int i11, int i12) {
        String strE;
        if (i11 < 0 || i11 >= i12) {
            if (i11 < 0) {
                strE = e("%s (%s) must not be negative", "index", Integer.valueOf(i11));
            } else {
                if (i12 < 0) {
                    throw new IllegalArgumentException(n2.q.g(i12, "negative size: "));
                }
                strE = e("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i11), Integer.valueOf(i12));
            }
            throw new IndexOutOfBoundsException(strE);
        }
    }

    public static void i(int i11, String str) {
        if (i11 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i11);
    }

    public static void k(boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException();
        }
    }

    public static int l(Object obj) {
        return a(obj == null ? 0 : obj.hashCode());
    }

    public static int m(Object obj, Object obj2, int i11, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iL = l(obj);
        int i12 = iL & i11;
        int iU = u(i12, obj3);
        if (iU != 0) {
            int i13 = ~i11;
            int i14 = iL & i13;
            int i15 = -1;
            while (true) {
                int i16 = iU - 1;
                int i17 = iArr[i16];
                int i18 = i17 & i11;
                if ((i17 & i13) != i14 || !Objects.equals(obj, objArr[i16]) || (objArr2 != null && !Objects.equals(obj2, objArr2[i16]))) {
                    if (i18 == 0) {
                        break;
                    }
                    i15 = i16;
                    iU = i18;
                } else {
                    if (i15 == -1) {
                        F(i12, i18, obj3);
                        return i16;
                    }
                    iArr[i15] = (iArr[i15] & i13) | (i18 & i11);
                    return i16;
                }
            }
        }
        return -1;
    }

    public static String n(String str) {
        int length = str.length();
        int i11 = 0;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i11 < length) {
                    char c8 = charArray[i11];
                    if (c8 >= 'a' && c8 <= 'z') {
                        charArray[i11] = (char) (c8 ^ ' ');
                    }
                    i11++;
                }
                return String.valueOf(charArray);
            }
            i11++;
        }
        return str;
    }

    public static String o(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static void q(int i11, int i12) {
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(E(i11, i12, "index"));
        }
    }

    public static void r(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        }
        if (obj2 == null) {
            throw new NullPointerException(df.f.l("null value in entry: ", obj.toString(), "=null"));
        }
    }

    public static void s(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw df.f.f(it);
        }
    }

    public static int u(int i11, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i11] & MessagePack.Code.EXT_TIMESTAMP;
        }
        return obj instanceof short[] ? (char) ((short[]) obj)[i11] : ((int[]) obj)[i11];
    }

    public static Type v(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new p0(v(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new q0(parameterizedType.getOwnerType(), (Class) parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new p0(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new s0(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    public static void w(int i11, int i12, int i13) {
        String strE;
        if (i11 < 0 || i12 < i11 || i12 > i13) {
            if (i11 < 0 || i11 > i13) {
                strE = E(i11, i13, "start index");
            } else {
                strE = (i12 < 0 || i12 > i13) ? E(i12, i13, "end index") : e("end index (%s) must not be less than start index (%s)", Integer.valueOf(i12), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(strE);
        }
    }

    public static void x(String str) {
        if (str.length() > 10000) {
            throw new NumberFormatException(df.f.l("Number string too large: ", str.substring(0, 30), "..."));
        }
    }

    public boolean B(CharSequence charSequence) {
        return D(charSequence) == -1;
    }

    public abstract String[] C(Class cls);

    public int D(CharSequence charSequence) {
        return G(0, charSequence);
    }

    public int G(int i11, CharSequence charSequence) {
        int length = charSequence.length();
        q(i11, length);
        while (i11 < length) {
            if (t(charSequence.charAt(i11))) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public abstract Constructor f(Class cls);

    public void j(BitSet bitSet) {
        for (int i11 = 65535; i11 >= 0; i11--) {
            if (t((char) i11)) {
                bitSet.set(i11);
            }
        }
    }

    public abstract Method p(Class cls, Field field);

    public abstract boolean t(char c8);

    public boolean y(CharSequence charSequence) {
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                return true;
            }
        } while (t(charSequence.charAt(length)));
        return false;
    }

    public abstract boolean z(Class cls);

    public static Class b(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            k(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) b(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return b(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException(k2.a.W("Expected a Class, ParameterizedType, or GenericArrayType, but <", String.valueOf(type), sFYok.slKjEH, type == null ? "null" : type.getClass().getName()));
    }
}
