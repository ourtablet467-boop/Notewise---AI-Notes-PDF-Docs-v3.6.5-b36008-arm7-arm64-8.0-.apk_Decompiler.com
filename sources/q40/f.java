package q40;

import gt.ZllD.AZrwAcPg;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;
import na.of;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements Map, Serializable, KMutableMap {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final f f36483o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f36484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f36485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f36486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f36487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f36491i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f36492j;
    public g k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public h f36493l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f36494m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f36495n;

    static {
        f fVar = new f(0);
        fVar.f36495n = true;
        f36483o = fVar;
    }

    public f() {
        this(8);
    }

    public final int a(Object obj) {
        d();
        while (true) {
            int iK = k(obj);
            int i11 = this.f36488f * 2;
            int length = this.f36487e.length / 2;
            if (i11 > length) {
                i11 = length;
            }
            int i12 = 0;
            while (true) {
                int[] iArr = this.f36487e;
                int i13 = iArr[iK];
                if (i13 <= 0) {
                    int i14 = this.f36489g;
                    Object[] objArr = this.f36484b;
                    if (i14 >= objArr.length) {
                        h(1);
                        break;
                    }
                    int i15 = i14 + 1;
                    this.f36489g = i15;
                    objArr[i14] = obj;
                    this.f36486d[i14] = iK;
                    iArr[iK] = i15;
                    this.f36492j++;
                    this.f36491i++;
                    if (i12 > this.f36488f) {
                        this.f36488f = i12;
                    }
                    return i14;
                }
                if (Intrinsics.areEqual(this.f36484b[i13 - 1], obj)) {
                    return -i13;
                }
                i12++;
                if (i12 > i11) {
                    l(this.f36487e.length * 2);
                    break;
                }
                iK = iK == 0 ? this.f36487e.length - 1 : iK - 1;
            }
        }
    }

    public final f b() {
        d();
        this.f36495n = true;
        if (this.f36492j > 0) {
            return this;
        }
        f fVar = f36483o;
        Intrinsics.checkNotNull(fVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return fVar;
    }

    @Override // java.util.Map
    public final void clear() {
        d();
        int i11 = this.f36489g - 1;
        if (i11 >= 0) {
            int i12 = 0;
            while (true) {
                int[] iArr = this.f36486d;
                int i13 = iArr[i12];
                if (i13 >= 0) {
                    this.f36487e[i13] = 0;
                    iArr[i12] = -1;
                }
                if (i12 == i11) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        of.b(0, this.f36489g, this.f36484b);
        Object[] objArr = this.f36485c;
        if (objArr != null) {
            of.b(0, this.f36489g, objArr);
        }
        this.f36492j = 0;
        this.f36489g = 0;
        this.f36491i++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return i(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return j(obj) >= 0;
    }

    public final void d() {
        if (this.f36495n) {
            throw new UnsupportedOperationException();
        }
    }

    public final void e(boolean z5) {
        int i11;
        Object[] objArr = this.f36485c;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            i11 = this.f36489g;
            if (i12 >= i11) {
                break;
            }
            int[] iArr = this.f36486d;
            int i14 = iArr[i12];
            if (i14 >= 0) {
                Object[] objArr2 = this.f36484b;
                objArr2[i13] = objArr2[i12];
                if (objArr != null) {
                    objArr[i13] = objArr[i12];
                }
                if (z5) {
                    iArr[i13] = i14;
                    this.f36487e[i14] = i13 + 1;
                }
                i13++;
            }
            i12++;
        }
        of.b(i13, i11, this.f36484b);
        if (objArr != null) {
            of.b(i13, this.f36489g, objArr);
        }
        this.f36489g = i13;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        g gVar = this.f36494m;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this, 0);
        this.f36494m = gVar2;
        return gVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.f36492j == map.size() && f(map.entrySet());
    }

    public final boolean f(Collection m11) {
        Intrinsics.checkNotNullParameter(m11, "m");
        for (Object obj : m11) {
            if (obj != null) {
                try {
                    if (!g((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean g(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        int i11 = i(entry.getKey());
        if (i11 < 0) {
            return false;
        }
        Object[] objArr = this.f36485c;
        Intrinsics.checkNotNull(objArr);
        return Intrinsics.areEqual(objArr[i11], entry.getValue());
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int i11 = i(obj);
        if (i11 < 0) {
            return null;
        }
        Object[] objArr = this.f36485c;
        Intrinsics.checkNotNull(objArr);
        return objArr[i11];
    }

    public final void h(int i11) {
        Object[] objArrCopyOf;
        Object[] objArr = this.f36484b;
        int length = objArr.length;
        int i12 = this.f36489g;
        int i13 = length - i12;
        int i14 = i12 - this.f36492j;
        if (i13 < i11 && i13 + i14 >= i11 && i14 >= objArr.length / 4) {
            e(true);
            return;
        }
        int i15 = i12 + i11;
        if (i15 < 0) {
            throw new OutOfMemoryError();
        }
        if (i15 > objArr.length) {
            int length2 = objArr.length;
            int i16 = length2 + (length2 >> 1);
            if (i16 - i15 < 0) {
                i16 = i15;
            }
            if (i16 - 2147483639 > 0) {
                i16 = i15 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i16);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(...)");
            this.f36484b = objArrCopyOf2;
            Object[] objArr2 = this.f36485c;
            if (objArr2 != null) {
                Intrinsics.checkNotNullParameter(objArr2, "<this>");
                objArrCopyOf = Arrays.copyOf(objArr2, i16);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            } else {
                objArrCopyOf = null;
            }
            this.f36485c = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(this.f36486d, i16);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.f36486d = iArrCopyOf;
            int iHighestOneBit = Integer.highestOneBit((i16 >= 1 ? i16 : 1) * 3);
            if (iHighestOneBit > this.f36487e.length) {
                l(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        Intrinsics.checkNotNullParameter(this, "map");
        d dVar = new d(this, 0);
        int i11 = 0;
        while (dVar.hasNext()) {
            int i12 = dVar.f31332b;
            f fVar = (f) dVar.f31335e;
            if (i12 >= fVar.f36489g) {
                throw new NoSuchElementException();
            }
            dVar.f31332b = i12 + 1;
            dVar.f31333c = i12;
            Object obj = fVar.f36484b[i12];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = fVar.f36485c;
            Intrinsics.checkNotNull(objArr);
            Object obj2 = objArr[dVar.f31333c];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            dVar.f();
            i11 += iHashCode ^ iHashCode2;
        }
        return i11;
    }

    public final int i(Object obj) {
        int iK = k(obj);
        int i11 = this.f36488f;
        while (true) {
            int i12 = this.f36487e[iK];
            if (i12 == 0) {
                return -1;
            }
            if (i12 > 0) {
                int i13 = i12 - 1;
                if (Intrinsics.areEqual(this.f36484b[i13], obj)) {
                    return i13;
                }
            }
            i11--;
            if (i11 < 0) {
                return -1;
            }
            iK = iK == 0 ? this.f36487e.length - 1 : iK - 1;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f36492j == 0;
    }

    public final int j(Object obj) {
        int i11 = this.f36489g;
        while (true) {
            i11--;
            if (i11 < 0) {
                return -1;
            }
            if (this.f36486d[i11] >= 0) {
                Object[] objArr = this.f36485c;
                Intrinsics.checkNotNull(objArr);
                if (Intrinsics.areEqual(objArr[i11], obj)) {
                    return i11;
                }
            }
        }
    }

    public final int k(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f36490h;
    }

    @Override // java.util.Map
    public final Set keySet() {
        g gVar = this.k;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this, 1);
        this.k = gVar2;
        return gVar2;
    }

    public final void l(int i11) {
        int[] iArr;
        this.f36491i++;
        int i12 = 0;
        if (this.f36489g > this.f36492j) {
            e(false);
        }
        this.f36487e = new int[i11];
        this.f36490h = Integer.numberOfLeadingZeros(i11) + 1;
        while (i12 < this.f36489g) {
            int i13 = i12 + 1;
            int iK = k(this.f36484b[i12]);
            int i14 = this.f36488f;
            while (true) {
                iArr = this.f36487e;
                if (iArr[iK] == 0) {
                    break;
                }
                i14--;
                if (i14 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                iK = iK == 0 ? iArr.length - 1 : iK - 1;
            }
            iArr[iK] = i13;
            this.f36486d[i12] = iK;
            i12 = i13;
        }
    }

    public final void m(int i11) {
        Object[] objArr = this.f36484b;
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        objArr[i11] = null;
        Object[] objArr2 = this.f36485c;
        if (objArr2 != null) {
            Intrinsics.checkNotNullParameter(objArr2, "<this>");
            objArr2[i11] = null;
        }
        int length = this.f36486d[i11];
        int i12 = this.f36488f * 2;
        int length2 = this.f36487e.length / 2;
        if (i12 > length2) {
            i12 = length2;
        }
        int i13 = i12;
        int i14 = 0;
        int i15 = length;
        do {
            length = length == 0 ? this.f36487e.length - 1 : length - 1;
            i14++;
            if (i14 > this.f36488f) {
                this.f36487e[i15] = 0;
            } else {
                int[] iArr = this.f36487e;
                int i16 = iArr[length];
                if (i16 == 0) {
                    iArr[i15] = 0;
                } else {
                    if (i16 < 0) {
                        iArr[i15] = -1;
                    } else {
                        int i17 = i16 - 1;
                        int iK = k(this.f36484b[i17]) - length;
                        int[] iArr2 = this.f36487e;
                        if ((iK & (iArr2.length - 1)) >= i14) {
                            iArr2[i15] = i16;
                            this.f36486d[i17] = i15;
                        }
                        i13--;
                    }
                    i15 = length;
                    i14 = 0;
                    i13--;
                }
            }
            this.f36486d[i11] = -1;
            this.f36492j--;
            this.f36491i++;
        } while (i13 >= 0);
        this.f36487e[i15] = -1;
        this.f36486d[i11] = -1;
        this.f36492j--;
        this.f36491i++;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        d();
        int iA = a(obj);
        Object[] objArr = this.f36485c;
        if (objArr == null) {
            int length = this.f36484b.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            this.f36485c = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i11 = (-iA) - 1;
        Object obj3 = objArr[i11];
        objArr[i11] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        d();
        int i11 = i(obj);
        if (i11 < 0) {
            return null;
        }
        Object[] objArr = this.f36485c;
        Intrinsics.checkNotNull(objArr);
        Object obj2 = objArr[i11];
        m(i11);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f36492j;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder((this.f36492j * 3) + 2);
        sb2.append("{");
        Intrinsics.checkNotNullParameter(this, "map");
        int i11 = 0;
        d dVar = new d(this, 0);
        while (dVar.hasNext()) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            Intrinsics.checkNotNullParameter(sb2, "sb");
            int i12 = dVar.f31332b;
            f fVar = (f) dVar.f31335e;
            if (i12 >= fVar.f36489g) {
                throw new NoSuchElementException();
            }
            dVar.f31332b = i12 + 1;
            dVar.f31333c = i12;
            Object obj = fVar.f36484b[i12];
            if (obj == fVar) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj);
            }
            sb2.append('=');
            Object[] objArr = fVar.f36485c;
            Intrinsics.checkNotNull(objArr);
            Object obj2 = objArr[dVar.f31333c];
            if (obj2 == fVar) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj2);
            }
            dVar.f();
            i11++;
        }
        sb2.append("}");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final Collection values() {
        h hVar = this.f36493l;
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(this);
        this.f36493l = hVar2;
        return hVar2;
    }

    public f(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        Object[] objArr = new Object[i11];
        int[] iArr = new int[i11];
        int iHighestOneBit = Integer.highestOneBit((i11 < 1 ? 1 : i11) * 3);
        this.f36484b = objArr;
        this.f36485c = null;
        this.f36486d = iArr;
        this.f36487e = new int[iHighestOneBit];
        this.f36488f = 2;
        this.f36489g = 0;
        this.f36490h = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    @Override // java.util.Map
    public final void putAll(Map from) {
        Intrinsics.checkNotNullParameter(from, "from");
        d();
        Set<Map.Entry> setEntrySet = from.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        h(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.f36485c;
            if (objArr == null) {
                int length = this.f36484b.length;
                if (length < 0) {
                    throw new IllegalArgumentException(AZrwAcPg.YGijmV);
                }
                objArr = new Object[length];
                this.f36485c = objArr;
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i11 = (-iA) - 1;
                if (!Intrinsics.areEqual(entry.getValue(), objArr[i11])) {
                    objArr[i11] = entry.getValue();
                }
            }
        }
    }
}
