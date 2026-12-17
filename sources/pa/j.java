package pa;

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
public final class j extends AbstractMap implements Serializable {
    public static final Object k = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Object f34776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int[] f34777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient Object[] f34778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient Object[] f34779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int f34780f = Math.min(Math.max(12, 1), 1073741823);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient int f34781g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient h f34782h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient h f34783i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient com.google.android.gms.internal.mlkit_vision_digital_ink.s3 f34784j;

    public final int[] a() {
        int[] iArr = this.f34777c;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] b() {
        Object[] objArr = this.f34778d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (g()) {
            return;
        }
        this.f34780f += 32;
        Map mapE = e();
        if (mapE != null) {
            this.f34780f = Math.min(Math.max(size(), 3), 1073741823);
            mapE.clear();
            this.f34776b = null;
            this.f34781g = 0;
            return;
        }
        Arrays.fill(b(), 0, this.f34781g, (Object) null);
        Arrays.fill(d(), 0, this.f34781g, (Object) null);
        Object obj = this.f34776b;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(a(), 0, this.f34781g, 0);
        this.f34781g = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapE = e();
        if (mapE != null) {
            return mapE.containsKey(obj);
        }
        return i(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapE = e();
        if (mapE != null) {
            return mapE.containsValue(obj);
        }
        for (int i11 = 0; i11 < this.f34781g; i11++) {
            if (na.ue.a(obj, d()[i11])) {
                return true;
            }
        }
        return false;
    }

    public final Object[] d() {
        Object[] objArr = this.f34779e;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Map e() {
        Object obj = this.f34776b;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        h hVar = this.f34783i;
        if (hVar == null) {
            hVar = new h(this, 0);
            this.f34783i = hVar;
        }
        return hVar;
    }

    public final void f(int i11, int i12) {
        Object obj = this.f34776b;
        Objects.requireNonNull(obj);
        int[] iArrA = a();
        Object[] objArrB = b();
        Object[] objArrD = d();
        int size = size();
        int i13 = size - 1;
        if (i11 >= i13) {
            objArrB[i11] = null;
            objArrD[i11] = null;
            iArrA[i11] = 0;
            return;
        }
        int i14 = i11 + 1;
        Object obj2 = objArrB[i13];
        objArrB[i11] = obj2;
        objArrD[i11] = objArrD[i13];
        objArrB[i13] = null;
        objArrD[i13] = null;
        iArrA[i11] = iArrA[i13];
        iArrA[i13] = 0;
        int iA = na.qe.a(obj2) & i12;
        int iB = na.pe.b(iA, obj);
        if (iB == size) {
            na.pe.d(iA, i14, obj);
            return;
        }
        while (true) {
            int i15 = iB - 1;
            int i16 = iArrA[i15];
            int i17 = i16 & i12;
            if (i17 == size) {
                iArrA[i15] = (i16 & (~i12)) | (i12 & i14);
                return;
            }
            iB = i17;
        }
    }

    public final boolean g() {
        return this.f34776b == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapE = e();
        if (mapE != null) {
            return mapE.get(obj);
        }
        int i11 = i(obj);
        if (i11 == -1) {
            return null;
        }
        return d()[i11];
    }

    public final int h() {
        return (1 << (this.f34780f & 31)) - 1;
    }

    public final int i(Object obj) {
        if (g()) {
            return -1;
        }
        int iA = na.qe.a(obj);
        int iH = h();
        Object obj2 = this.f34776b;
        Objects.requireNonNull(obj2);
        int iB = na.pe.b(iA & iH, obj2);
        if (iB != 0) {
            int i11 = ~iH;
            int i12 = iA & i11;
            do {
                int i13 = iB - 1;
                int i14 = a()[i13];
                if ((i14 & i11) == i12 && na.ue.a(obj, b()[i13])) {
                    return i13;
                }
                iB = i14 & iH;
            } while (iB != 0);
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final int j(int i11, int i12, int i13, int i14) {
        int i15 = i12 - 1;
        Object objC = na.pe.c(i12);
        if (i14 != 0) {
            na.pe.d(i13 & i15, i14 + 1, objC);
        }
        Object obj = this.f34776b;
        Objects.requireNonNull(obj);
        int[] iArrA = a();
        for (int i16 = 0; i16 <= i11; i16++) {
            int iB = na.pe.b(i16, obj);
            while (iB != 0) {
                int i17 = iB - 1;
                int i18 = iArrA[i17];
                int i19 = ((~i11) & i18) | i16;
                int i21 = i19 & i15;
                int iB2 = na.pe.b(i21, objC);
                na.pe.d(i21, iB, objC);
                iArrA[i17] = ((~i15) & i19) | (iB2 & i15);
                iB = i18 & i11;
            }
        }
        this.f34776b = objC;
        this.f34780f = ((32 - Integer.numberOfLeadingZeros(i15)) & 31) | (this.f34780f & (-32));
        return i15;
    }

    public final Object k(Object obj) {
        if (!g()) {
            int iH = h();
            Object obj2 = this.f34776b;
            Objects.requireNonNull(obj2);
            int iA = na.pe.a(obj, null, iH, obj2, a(), b(), null);
            if (iA != -1) {
                Object obj3 = d()[iA];
                f(iA, iH);
                this.f34781g--;
                this.f34780f += 32;
                return obj3;
            }
        }
        return k;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        h hVar = this.f34782h;
        if (hVar == null) {
            hVar = new h(this, 1);
            this.f34782h = hVar;
        }
        return hVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i11;
        int i12 = 32;
        if (g()) {
            if (!g()) {
                throw new IllegalStateException("Arrays already allocated");
            }
            int i13 = this.f34780f;
            int iMax = Math.max(i13 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.f34776b = na.pe.c(iMax2);
            this.f34780f = ((32 - Integer.numberOfLeadingZeros(iMax2 - 1)) & 31) | (this.f34780f & (-32));
            this.f34777c = new int[i13];
            this.f34778d = new Object[i13];
            this.f34779e = new Object[i13];
        }
        Map mapE = e();
        if (mapE != null) {
            return mapE.put(obj, obj2);
        }
        int[] iArrA = a();
        Object[] objArrB = b();
        Object[] objArrD = d();
        int i14 = this.f34781g;
        int i15 = i14 + 1;
        int iA = na.qe.a(obj);
        int iH = h();
        int i16 = iA & iH;
        Object obj3 = this.f34776b;
        Objects.requireNonNull(obj3);
        int iB = na.pe.b(i16, obj3);
        if (iB == 0) {
            if (i15 > iH) {
                iH = j(iH, (iH + 1) * (iH < 32 ? 4 : 2), iA, i14);
            } else {
                Object obj4 = this.f34776b;
                Objects.requireNonNull(obj4);
                na.pe.d(i16, i15, obj4);
            }
            i11 = 1;
        } else {
            int i17 = ~iH;
            int i18 = iA & i17;
            int i19 = 0;
            while (true) {
                int i21 = iB - 1;
                int i22 = iArrA[i21];
                i11 = 1;
                int i23 = i22 & i17;
                int i24 = i12;
                if (i23 == i18 && na.ue.a(obj, objArrB[i21])) {
                    Object obj5 = objArrD[i21];
                    objArrD[i21] = obj2;
                    return obj5;
                }
                int i25 = i22 & iH;
                int i26 = i19 + 1;
                if (i25 == 0) {
                    if (i26 < 9) {
                        if (i15 <= iH) {
                            iArrA[i21] = (i15 & iH) | i23;
                            break;
                        }
                        iH = j(iH, (iH + 1) * (iH < i24 ? 4 : 2), iA, i14);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(h() + 1, 1.0f);
                    int i27 = isEmpty() ? -1 : 0;
                    while (i27 >= 0) {
                        linkedHashMap.put(b()[i27], d()[i27]);
                        int i28 = i27 + 1;
                        i27 = i28 < this.f34781g ? i28 : -1;
                    }
                    this.f34776b = linkedHashMap;
                    this.f34777c = null;
                    this.f34778d = null;
                    this.f34779e = null;
                    this.f34780f += 32;
                    return linkedHashMap.put(obj, obj2);
                }
                i19 = i26;
                iB = i25;
                i12 = i24;
            }
        }
        int length = a().length;
        if (i15 > length) {
            int i29 = i11;
            int iMin = Math.min(1073741823, (Math.max(i29, length >>> 1) + length) | i29);
            if (iMin != length) {
                this.f34777c = Arrays.copyOf(a(), iMin);
                this.f34778d = Arrays.copyOf(b(), iMin);
                this.f34779e = Arrays.copyOf(d(), iMin);
            }
        }
        a()[i14] = (~iH) & iA;
        b()[i14] = obj;
        d()[i14] = obj2;
        this.f34781g = i15;
        this.f34780f += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapE = e();
        if (mapE != null) {
            return mapE.remove(obj);
        }
        Object objK = k(obj);
        if (objK == k) {
            objK = null;
        }
        return objK;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapE = e();
        return mapE != null ? mapE.size() : this.f34781g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        com.google.android.gms.internal.mlkit_vision_digital_ink.s3 s3Var = this.f34784j;
        if (s3Var == null) {
            s3Var = new com.google.android.gms.internal.mlkit_vision_digital_ink.s3(5, this);
            this.f34784j = s3Var;
        }
        return s3Var;
    }
}
