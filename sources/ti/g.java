package ti;

import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import xh.ILq.ctspoNwSI;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends e {
    private final Class<?> clazz;
    private Object obj;

    public g(Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.clazz = clazz;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // ti.e
    public Object resolve(b provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Object obj = this.obj;
        if (obj != null) {
            return obj;
        }
        Constructor<?>[] constructors = this.clazz.getConstructors();
        Intrinsics.checkNotNullExpressionValue(constructors, "getConstructors(...)");
        for (Constructor<?> constructor : constructors) {
            Intrinsics.checkNotNull(constructor);
            if (doesHaveAllParameters(constructor, provider)) {
                ArrayList arrayList = new ArrayList();
                Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
                for (Type type : genericParameterTypes) {
                    if (type instanceof ParameterizedType) {
                        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                        Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
                        Intrinsics.checkNotNullParameter(actualTypeArguments, "<this>");
                        Type type2 = actualTypeArguments.length == 0 ? null : actualTypeArguments[0];
                        if (type2 instanceof WildcardType) {
                            Type[] upperBounds = ((WildcardType) type2).getUpperBounds();
                            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
                            Intrinsics.checkNotNullParameter(upperBounds, "<this>");
                            if (upperBounds.length == 0) {
                                throw new NoSuchElementException("Array is empty.");
                            }
                            Type type3 = upperBounds[0];
                            if (type3 instanceof Class) {
                                arrayList.add(provider.getAllServices((Class) type3));
                            } else {
                                arrayList.add(null);
                            }
                        } else if (type2 instanceof Class) {
                            arrayList.add(provider.getAllServices((Class) type2));
                        } else {
                            arrayList.add(null);
                        }
                    } else if (type instanceof Class) {
                        arrayList.add(provider.getService((Class) type));
                    } else {
                        arrayList.add(null);
                    }
                }
                Object[] array = arrayList.toArray(new Object[0]);
                this.obj = constructor.newInstance(Arrays.copyOf(array, array.length));
                break;
            }
        }
        return this.obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private final boolean doesHaveAllParameters(Constructor<?> constructor, b bVar) {
        Type type;
        Type[] genericParameterTypes = constructor.getGenericParameterTypes();
        Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
        for (Type type2 : genericParameterTypes) {
            boolean z5 = type2 instanceof ParameterizedType;
            String str = ctspoNwSI.ZTeGKHydr;
            if (z5) {
                Type[] actualTypeArguments = ((ParameterizedType) type2).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
                Intrinsics.checkNotNullParameter(actualTypeArguments, "<this>");
                if (actualTypeArguments.length != 0) {
                    type = actualTypeArguments[0];
                } else {
                    type = null;
                }
                Type type3 = type;
                if (type3 instanceof WildcardType) {
                    Type[] upperBounds = ((WildcardType) type3).getUpperBounds();
                    Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
                    Intrinsics.checkNotNullParameter(upperBounds, "<this>");
                    if (upperBounds.length != 0) {
                        Type type4 = upperBounds[0];
                        if ((type4 instanceof Class) && !bVar.hasService((Class) type4)) {
                            com.onesignal.debug.internal.logging.b.error$default(str + constructor + " could not find service: " + type4, null, 2, null);
                            return false;
                        }
                    } else {
                        throw new NoSuchElementException("Array is empty.");
                    }
                } else {
                    if (type3 instanceof Class) {
                        if (!bVar.hasService((Class) type3)) {
                            com.onesignal.debug.internal.logging.b.error$default(str + constructor + " could not find service: " + type3, null, 2, null);
                        }
                    }
                    return false;
                }
            } else if (type2 instanceof Class) {
                if (!bVar.hasService((Class) type2)) {
                    com.onesignal.debug.internal.logging.b.error$default(str + constructor + " could not find service: " + type2, null, 2, null);
                    return false;
                }
            } else {
                com.onesignal.debug.internal.logging.b.error$default(str + constructor + " could not identify param type: " + type2, null, 2, null);
                return false;
            }
        }
        return true;
    }
}
