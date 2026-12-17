package w;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import na.fe;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f43704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f43705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f43706d;

    public k(int i11) {
        this.f43704b = i11 == 0 ? x.a.f44771a : new int[i11];
        this.f43705c = i11 == 0 ? x.a.f44773c : new Object[i11 << 1];
    }

    public final int a(Object obj) {
        int i11 = this.f43706d * 2;
        Object[] objArr = this.f43705c;
        if (obj == null) {
            for (int i12 = 1; i12 < i11; i12 += 2) {
                if (objArr[i12] == null) {
                    return i12 >> 1;
                }
            }
        } else {
            for (int i13 = 1; i13 < i11; i13 += 2) {
                if (Intrinsics.areEqual(obj, objArr[i13])) {
                    return i13 >> 1;
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void b(int i11) {
        int i12 = this.f43706d;
        int[] iArr = this.f43704b;
        if (iArr.length < i11) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i11);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.f43704b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f43705c, i11 * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.f43705c = objArrCopyOf;
        }
        if (this.f43706d != i12) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void clear() {
        if (this.f43706d > 0) {
            this.f43704b = x.a.f44771a;
            this.f43705c = x.a.f44773c;
            this.f43706d = 0;
        }
        if (this.f43706d > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return e(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d(int i11, Object obj) {
        int i12 = this.f43706d;
        if (i12 == 0) {
            return -1;
        }
        int iA = x.a.a(this.f43704b, i12, i11);
        if (iA < 0 || Intrinsics.areEqual(obj, this.f43705c[iA << 1])) {
            return iA;
        }
        int i13 = iA + 1;
        while (i13 < i12 && this.f43704b[i13] == i11) {
            if (Intrinsics.areEqual(obj, this.f43705c[i13 << 1])) {
                return i13;
            }
            i13++;
        }
        for (int i14 = iA - 1; i14 >= 0 && this.f43704b[i14] == i11; i14--) {
            if (Intrinsics.areEqual(obj, this.f43705c[i14 << 1])) {
                return i14;
            }
        }
        return ~i13;
    }

    public final int e(Object obj) {
        return obj == null ? f() : d(obj.hashCode(), obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof k) {
                int i11 = this.f43706d;
                if (i11 != ((k) obj).f43706d) {
                    return false;
                }
                k kVar = (k) obj;
                for (int i12 = 0; i12 < i11; i12++) {
                    Object objG = g(i12);
                    Object objK = k(i12);
                    Object obj2 = kVar.get(objG);
                    if (objK == null) {
                        if (obj2 == null && kVar.containsKey(objG)) {
                        }
                        return false;
                    }
                    if (!Intrinsics.areEqual(objK, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (obj instanceof Map) {
                if (this.f43706d != ((Map) obj).size()) {
                    return false;
                }
                int i13 = this.f43706d;
                for (int i14 = 0; i14 < i13; i14++) {
                    Object objG2 = g(i14);
                    Object objK2 = k(i14);
                    Object obj3 = ((Map) obj).get(objG2);
                    if (objK2 == null) {
                        if (obj3 == null && ((Map) obj).containsKey(objG2)) {
                        }
                        return false;
                    }
                    if (!Intrinsics.areEqual(objK2, obj3)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
        }
    }

    public final int f() {
        int i11 = this.f43706d;
        if (i11 == 0) {
            return -1;
        }
        int iA = x.a.a(this.f43704b, i11, 0);
        if (iA < 0 || this.f43705c[iA << 1] == null) {
            return iA;
        }
        int i12 = iA + 1;
        while (i12 < i11 && this.f43704b[i12] == 0) {
            if (this.f43705c[i12 << 1] == null) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iA - 1; i13 >= 0 && this.f43704b[i13] == 0; i13--) {
            if (this.f43705c[i13 << 1] == null) {
                return i13;
            }
        }
        return ~i12;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Object g(int i11) {
        boolean z5 = false;
        if (i11 >= 0 && i11 < this.f43706d) {
            z5 = true;
        }
        if (z5) {
            return this.f43705c[i11 << 1];
        }
        x.a.c("Expected index to be within 0..size()-1, but was " + i11);
        throw null;
    }

    public Object get(Object obj) {
        int iE = e(obj);
        if (iE >= 0) {
            return this.f43705c[(iE << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iE = e(obj);
        return iE >= 0 ? this.f43705c[(iE << 1) + 1] : obj2;
    }

    public void h(e map) {
        Intrinsics.checkNotNullParameter(map, "map");
        int i11 = map.f43706d;
        b(this.f43706d + i11);
        if (this.f43706d != 0) {
            for (int i12 = 0; i12 < i11; i12++) {
                put(map.g(i12), map.k(i12));
            }
        } else if (i11 > 0) {
            fe.c(0, 0, i11, map.f43704b, this.f43704b);
            fe.d(0, 0, i11 << 1, map.f43705c, this.f43705c);
            this.f43706d = i11;
        }
    }

    public int hashCode() {
        int[] iArr = this.f43704b;
        Object[] objArr = this.f43705c;
        int i11 = this.f43706d;
        int i12 = 1;
        int i13 = 0;
        int iHashCode = 0;
        while (i13 < i11) {
            Object obj = objArr[i12];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i13];
            i13++;
            i12 += 2;
        }
        return iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d3  */
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public Object i(int i11) {
        int i12;
        if (i11 < 0 || i11 >= (i12 = this.f43706d)) {
            x.a.c("Expected index to be within 0..size()-1, but was " + i11);
            throw null;
        }
        Object[] objArr = this.f43705c;
        int i13 = i11 << 1;
        Object obj = objArr[i13 + 1];
        if (i12 <= 1) {
            clear();
            return obj;
        }
        int i14 = i12 - 1;
        int[] iArr = this.f43704b;
        int i15 = 8;
        if (iArr.length > 8 && i12 < iArr.length / 3) {
            if (i12 > 8) {
                i15 = i12 + (i12 >> 1);
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i15);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.f43704b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f43705c, i15 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.f43705c = objArrCopyOf;
            if (i12 != this.f43706d) {
                throw new ConcurrentModificationException();
            }
            if (i11 > 0) {
                fe.c(0, 0, i11, iArr, this.f43704b);
                fe.d(0, 0, i13, objArr, this.f43705c);
            }
            if (i11 < i14) {
                int i16 = i11 + 1;
                fe.c(i11, i16, i12, iArr, this.f43704b);
                fe.d(i13, i16 << 1, i12 << 1, objArr, this.f43705c);
            }
            if (i12 == this.f43706d) {
                throw new ConcurrentModificationException();
            }
            this.f43706d = i14;
            return obj;
        }
        if (i11 < i14) {
            int i17 = i11 + 1;
            fe.c(i11, i17, i12, iArr, iArr);
            Object[] objArr2 = this.f43705c;
            fe.d(i13, i17 << 1, i12 << 1, objArr2, objArr2);
        }
        Object[] objArr3 = this.f43705c;
        int i18 = i14 << 1;
        objArr3[i18] = null;
        objArr3[i18 + 1] = null;
        if (i12 == this.f43706d) {
            throw new ConcurrentModificationException();
        }
        this.f43706d = i14;
        return obj;
    }

    public final boolean isEmpty() {
        return this.f43706d <= 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Object j(int i11, Object obj) {
        boolean z5 = false;
        if (i11 >= 0 && i11 < this.f43706d) {
            z5 = true;
        }
        if (!z5) {
            x.a.c("Expected index to be within 0..size()-1, but was " + i11);
            throw null;
        }
        int i12 = (i11 << 1) + 1;
        Object[] objArr = this.f43705c;
        Object obj2 = objArr[i12];
        objArr[i12] = obj;
        return obj2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Object k(int i11) {
        boolean z5 = false;
        if (i11 >= 0 && i11 < this.f43706d) {
            z5 = true;
        }
        if (z5) {
            return this.f43705c[(i11 << 1) + 1];
        }
        x.a.c("Expected index to be within 0..size()-1, but was " + i11);
        throw null;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public Object put(Object obj, Object obj2) {
        int i11 = this.f43706d;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iD = obj != null ? d(iHashCode, obj) : f();
        if (iD >= 0) {
            int i12 = (iD << 1) + 1;
            Object[] objArr = this.f43705c;
            Object obj3 = objArr[i12];
            objArr[i12] = obj2;
            return obj3;
        }
        int i13 = ~iD;
        int[] iArr = this.f43704b;
        if (i11 >= iArr.length) {
            int i14 = 8;
            if (i11 >= 8) {
                i14 = (i11 >> 1) + i11;
            } else if (i11 < 4) {
                i14 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i14);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.f43704b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f43705c, i14 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.f43705c = objArrCopyOf;
            if (i11 != this.f43706d) {
                throw new ConcurrentModificationException();
            }
        }
        if (i13 < i11) {
            int[] iArr2 = this.f43704b;
            int i15 = i13 + 1;
            fe.c(i15, i13, i11, iArr2, iArr2);
            Object[] objArr2 = this.f43705c;
            fe.d(i15 << 1, i13 << 1, this.f43706d << 1, objArr2, objArr2);
        }
        int i16 = this.f43706d;
        if (i11 == i16) {
            int[] iArr3 = this.f43704b;
            if (i13 < iArr3.length) {
                iArr3[i13] = iHashCode;
                Object[] objArr3 = this.f43705c;
                int i17 = i13 << 1;
                objArr3[i17] = obj;
                objArr3[i17 + 1] = obj2;
                this.f43706d = i16 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iE = e(obj);
        if (iE >= 0) {
            return i(iE);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE >= 0) {
            return j(iE, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f43706d;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f43706d * 28);
        sb2.append('{');
        int i11 = this.f43706d;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            Object objG = g(i12);
            if (objG != sb2) {
                sb2.append(objG);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object objK = k(i12);
            if (objK != sb2) {
                sb2.append(objK);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public final boolean remove(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE < 0 || !Intrinsics.areEqual(obj2, k(iE))) {
            return false;
        }
        i(iE);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iE = e(obj);
        if (iE < 0 || !Intrinsics.areEqual(obj2, k(iE))) {
            return false;
        }
        j(iE, obj3);
        return true;
    }
}
