package e60;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c60.f[] f17872a = new c60.f[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a60.a[] f17873b = new a60.a[0];

    public static final b0 a(a60.a primitiveSerializer, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(primitiveSerializer, "primitiveSerializer");
        return new b0(name, new c0(primitiveSerializer));
    }

    public static final Set b(c60.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        if (fVar instanceof k) {
            return ((k) fVar).b();
        }
        HashSet hashSet = new HashSet(fVar.f());
        int iF = fVar.f();
        for (int i11 = 0; i11 < iF; i11++) {
            hashSet.add(fVar.g(i11));
        }
        return hashSet;
    }

    public static final c60.f[] c(List list) {
        c60.f[] fVarArr;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        return (list == null || (fVarArr = (c60.f[]) list.toArray(new c60.f[0])) == null) ? f17872a : fVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [int] */
    /* JADX WARN: Type inference failed for: r13v7 */
    public static final w d(String serialName, Enum[] values, String[] strArr, Annotation[][] entryAnnotations) {
        String[] names = strArr;
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(names, "names");
        Intrinsics.checkNotNullParameter(entryAnnotations, "entryAnnotations");
        v descriptor = new v(serialName, values.length);
        int length = values.length;
        boolean z5 = false;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            Enum r11 = values[i11];
            int i13 = i12 + 1;
            String strName = (String) p40.i.q(names, i12);
            if (strName == null) {
                strName = r11.name();
            }
            descriptor.k(strName, z5);
            Annotation[] annotationArr = (Annotation[]) p40.i.q(entryAnnotations, i12);
            if (annotationArr != null) {
                int length2 = annotationArr.length;
                for (?? r13 = z5; r13 < length2; r13++) {
                    Annotation annotation = annotationArr[r13];
                    Intrinsics.checkNotNullParameter(annotation, "annotation");
                    int i14 = descriptor.f17887d;
                    List[] listArr = descriptor.f17889f;
                    List arrayList = listArr[i14];
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                        listArr[descriptor.f17887d] = arrayList;
                    }
                    arrayList.add(annotation);
                }
            }
            i11++;
            names = strArr;
            i12 = i13;
            z5 = false;
        }
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        w wVar = new w(serialName, values);
        wVar.f17908c = descriptor;
        return wVar;
    }

    public static final w e(String serialName, Enum[] values) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        return new w(serialName, values);
    }

    public static final int f(c60.f fVar, c60.f[] typeParams) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        int iHashCode = (fVar.a().hashCode() * 31) + Arrays.hashCode(typeParams);
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        int iF = fVar.f();
        int i11 = 1;
        while (true) {
            int iHashCode2 = 0;
            if (!(iF > 0)) {
                break;
            }
            int i12 = iF - 1;
            int i13 = i11 * 31;
            String strA = fVar.i(fVar.f() - iF).a();
            if (strA != null) {
                iHashCode2 = strA.hashCode();
            }
            i11 = i13 + iHashCode2;
            iF = i12;
        }
        int iF2 = fVar.f();
        int iHashCode3 = 1;
        while (true) {
            if (!(iF2 > 0)) {
                return (((iHashCode * 31) + i11) * 31) + iHashCode3;
            }
            int i14 = iF2 - 1;
            int i15 = iHashCode3 * 31;
            la.u uVarE = fVar.i(fVar.f() - iF2).e();
            iHashCode3 = i15 + (uVarE != null ? uVarE.hashCode() : 0);
            iF2 = i14;
        }
    }

    public static final void g(int i11, int i12, c60.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        ArrayList missingFields = new ArrayList();
        int i13 = (~i11) & i12;
        for (int i14 = 0; i14 < 32; i14++) {
            if ((i13 & 1) != 0) {
                missingFields.add(descriptor.g(i14));
            }
            i13 >>>= 1;
        }
        String serialName = descriptor.a();
        Intrinsics.checkNotNullParameter(missingFields, "missingFields");
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        throw new MissingFieldException(missingFields, missingFields.size() == 1 ? s.f.q(new StringBuilder("Field '"), (String) missingFields.get(0), "' is required for type with serial name '", serialName, "', but it was missing") : "Fields " + missingFields + " are required for type with serial name '" + serialName + "', but they were missing", null);
    }

    public static final void h(i50.c baseClass, String str) {
        String string;
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        String str2 = "in the polymorphic scope of '" + baseClass.getSimpleName() + '\'';
        if (str == null) {
            string = df.f.g('.', "Class discriminator was missing and no default serializers were registered ", str2);
        } else {
            StringBuilder sbY = k2.a.Y("Serializer for subclass '", str, "' is not found ", str2, ".\nCheck if class with serial name '");
            a2.b.q(sbY, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbY.append(baseClass.getSimpleName());
            sbY.append("' has to be sealed and '@Serializable'.");
            string = sbY.toString();
        }
        throw new SerializationException(string);
    }
}
