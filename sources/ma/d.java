package ma;

import com.google.android.gms.internal.mlkit_vision_digital_ink.s3;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends AbstractMap implements Serializable {
    public static final Object k = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Object f28719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int[] f28720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient Object[] f28721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient Object[] f28722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int f28723f = Math.min(Math.max(3, 1), 1073741823);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient int f28724g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient c f28725h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient c f28726i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient s3 f28727j;

    public final Object[] a() {
        Object[] objArr = this.f28721d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] b() {
        Object[] objArr = this.f28722e;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (f()) {
            return;
        }
        this.f28723f += 32;
        Map mapD = d();
        if (mapD != null) {
            this.f28723f = Math.min(Math.max(size(), 3), 1073741823);
            mapD.clear();
            this.f28719b = null;
            this.f28724g = 0;
            return;
        }
        Arrays.fill(a(), 0, this.f28724g, (Object) null);
        Arrays.fill(b(), 0, this.f28724g, (Object) null);
        Object obj = this.f28719b;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(k(), 0, this.f28724g, 0);
        this.f28724g = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.containsKey(obj);
        }
        return h(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.containsValue(obj);
        }
        for (int i11 = 0; i11 < this.f28724g; i11++) {
            if (Objects.equals(obj, b()[i11])) {
                return true;
            }
        }
        return false;
    }

    public final Map d() {
        Object obj = this.f28719b;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void e(int i11, int i12) {
        Object obj = this.f28719b;
        Objects.requireNonNull(obj);
        int[] iArrK = k();
        Object[] objArrA = a();
        Object[] objArrB = b();
        int size = size();
        int i13 = size - 1;
        if (i11 >= i13) {
            objArrA[i11] = null;
            objArrB[i11] = null;
            iArrK[i11] = 0;
            return;
        }
        int i14 = i11 + 1;
        Object obj2 = objArrA[i13];
        objArrA[i11] = obj2;
        objArrB[i11] = objArrB[i13];
        objArrA[i13] = null;
        objArrB[i13] = null;
        iArrK[i11] = iArrK[i13];
        iArrK[i13] = 0;
        int iL = t0.l(obj2) & i12;
        int iU = t0.u(iL, obj);
        if (iU == size) {
            t0.F(iL, i14, obj);
            return;
        }
        while (true) {
            int i15 = iU - 1;
            int i16 = iArrK[i15];
            int i17 = i16 & i12;
            if (i17 == size) {
                iArrK[i15] = (i16 & (~i12)) | (i12 & i14);
                return;
            }
            iU = i17;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        c cVar = this.f28726i;
        if (cVar == null) {
            cVar = new c(this, 0);
            this.f28726i = cVar;
        }
        return cVar;
    }

    public final boolean f() {
        return this.f28719b == null;
    }

    public final int g() {
        return (1 << (this.f28723f & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.get(obj);
        }
        int iH = h(obj);
        if (iH == -1) {
            return null;
        }
        return b()[iH];
    }

    public final int h(Object obj) {
        if (f()) {
            return -1;
        }
        int iL = t0.l(obj);
        int iG = g();
        Object obj2 = this.f28719b;
        Objects.requireNonNull(obj2);
        int iU = t0.u(iL & iG, obj2);
        if (iU != 0) {
            int i11 = ~iG;
            int i12 = iL & i11;
            do {
                int i13 = iU - 1;
                int i14 = k()[i13];
                if ((i14 & i11) == i12 && Objects.equals(obj, a()[i13])) {
                    return i13;
                }
                iU = i14 & iG;
            } while (iU != 0);
        }
        return -1;
    }

    public final int i(int i11, int i12, int i13, int i14) {
        int i15 = i12 - 1;
        Object objA = t0.A(i12);
        if (i14 != 0) {
            t0.F(i13 & i15, i14 + 1, objA);
        }
        Object obj = this.f28719b;
        Objects.requireNonNull(obj);
        int[] iArrK = k();
        for (int i16 = 0; i16 <= i11; i16++) {
            int iU = t0.u(i16, obj);
            while (iU != 0) {
                int i17 = iU - 1;
                int i18 = iArrK[i17];
                int i19 = ((~i11) & i18) | i16;
                int i21 = i19 & i15;
                int iU2 = t0.u(i21, objA);
                t0.F(i21, iU, objA);
                iArrK[i17] = ((~i15) & i19) | (iU2 & i15);
                iU = i18 & i11;
            }
        }
        this.f28719b = objA;
        this.f28723f = ((32 - Integer.numberOfLeadingZeros(i15)) & 31) | (this.f28723f & (-32));
        return i15;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Object j(Object obj) {
        if (!f()) {
            int iG = g();
            Object obj2 = this.f28719b;
            Objects.requireNonNull(obj2);
            int iM = t0.m(obj, null, iG, obj2, k(), a(), null);
            if (iM != -1) {
                Object obj3 = b()[iM];
                e(iM, iG);
                this.f28724g--;
                this.f28723f += 32;
                return obj3;
            }
        }
        return k;
    }

    public final int[] k() {
        int[] iArr = this.f28720c;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        c cVar = this.f28725h;
        if (cVar == null) {
            cVar = new c(this, 1);
            this.f28725h = cVar;
        }
        return cVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i11;
        int i12 = 32;
        if (f()) {
            if (!f()) {
                throw new IllegalStateException("Arrays already allocated");
            }
            int i13 = this.f28723f;
            int iMax = Math.max(i13 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.f28719b = t0.A(iMax2);
            this.f28723f = ((32 - Integer.numberOfLeadingZeros(iMax2 - 1)) & 31) | (this.f28723f & (-32));
            this.f28720c = new int[i13];
            this.f28721d = new Object[i13];
            this.f28722e = new Object[i13];
        }
        Map mapD = d();
        if (mapD != null) {
            return mapD.put(obj, obj2);
        }
        int[] iArrK = k();
        Object[] objArrA = a();
        Object[] objArrB = b();
        int i14 = this.f28724g;
        int i15 = i14 + 1;
        int iL = t0.l(obj);
        int iG = g();
        int i16 = iL & iG;
        Object obj3 = this.f28719b;
        Objects.requireNonNull(obj3);
        int iU = t0.u(i16, obj3);
        if (iU == 0) {
            if (i15 > iG) {
                iG = i(iG, (iG + 1) * (iG < 32 ? 4 : 2), iL, i14);
            } else {
                Object obj4 = this.f28719b;
                Objects.requireNonNull(obj4);
                t0.F(i16, i15, obj4);
            }
            i11 = 1;
        } else {
            int i17 = ~iG;
            int i18 = iL & i17;
            int i19 = 0;
            while (true) {
                int i21 = iU - 1;
                int i22 = iArrK[i21];
                i11 = 1;
                int i23 = i22 & i17;
                int i24 = i12;
                if (i23 == i18 && Objects.equals(obj, objArrA[i21])) {
                    Object obj5 = objArrB[i21];
                    objArrB[i21] = obj2;
                    return obj5;
                }
                int i25 = i22 & iG;
                int i26 = i19 + 1;
                if (i25 == 0) {
                    if (i26 < 9) {
                        if (i15 <= iG) {
                            iArrK[i21] = (i15 & iG) | i23;
                            break;
                        }
                        iG = i(iG, (iG + 1) * (iG < i24 ? 4 : 2), iL, i14);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(g() + 1, 1.0f);
                    int i27 = isEmpty() ? -1 : 0;
                    while (i27 >= 0) {
                        linkedHashMap.put(a()[i27], b()[i27]);
                        int i28 = i27 + 1;
                        i27 = i28 < this.f28724g ? i28 : -1;
                    }
                    this.f28719b = linkedHashMap;
                    this.f28720c = null;
                    this.f28721d = null;
                    this.f28722e = null;
                    this.f28723f += 32;
                    return linkedHashMap.put(obj, obj2);
                }
                i19 = i26;
                iU = i25;
                i12 = i24;
            }
        }
        int length = k().length;
        if (i15 > length) {
            int i29 = i11;
            int iMin = Math.min(1073741823, (Math.max(i29, length >>> 1) + length) | i29);
            if (iMin != length) {
                this.f28720c = Arrays.copyOf(k(), iMin);
                this.f28721d = Arrays.copyOf(a(), iMin);
                this.f28722e = Arrays.copyOf(b(), iMin);
            }
        }
        k()[i14] = (~iG) & iL;
        a()[i14] = obj;
        b()[i14] = obj2;
        this.f28724g = i15;
        this.f28723f += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.remove(obj);
        }
        Object objJ = j(obj);
        if (objJ == k) {
            objJ = null;
        }
        return objJ;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapD = d();
        return mapD != null ? mapD.size() : this.f28724g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        s3 s3Var = this.f28727j;
        if (s3Var == null) {
            s3Var = new s3(2, this);
            this.f28727j = s3Var;
        }
        return s3Var;
    }
}
