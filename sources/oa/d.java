package oa;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends AbstractMap implements Serializable {
    public static final Object k = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Object f31849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int[] f31850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient Object[] f31851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient Object[] f31852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int f31853f = Math.min(Math.max(12, 1), 1073741823);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient int f31854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient b f31855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient b f31856i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient com.google.android.gms.internal.mlkit_vision_digital_ink.s3 f31857j;

    public final Map a() {
        Object obj = this.f31849b;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void b(int i11, int i12) {
        Object obj = this.f31849b;
        obj.getClass();
        int[] iArr = this.f31850c;
        iArr.getClass();
        Object[] objArr = this.f31851d;
        objArr.getClass();
        Object[] objArr2 = this.f31852e;
        objArr2.getClass();
        int size = size();
        int i13 = size - 1;
        if (i11 >= i13) {
            objArr[i11] = null;
            objArr2[i11] = null;
            iArr[i11] = 0;
            return;
        }
        int i14 = i11 + 1;
        Object obj2 = objArr[i13];
        objArr[i11] = obj2;
        objArr2[i11] = objArr2[i13];
        objArr[i13] = null;
        objArr2[i13] = null;
        iArr[i11] = iArr[i13];
        iArr[i13] = 0;
        int iA = na.vc.a(obj2) & i12;
        int iB = na.uc.b(iA, obj);
        if (iB == size) {
            na.uc.d(iA, i14, obj);
            return;
        }
        while (true) {
            int i15 = iB - 1;
            int i16 = iArr[i15];
            int i17 = i16 & i12;
            if (i17 == size) {
                iArr[i15] = (i16 & (~i12)) | (i12 & i14);
                return;
            }
            iB = i17;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (d()) {
            return;
        }
        this.f31853f += 32;
        Map mapA = a();
        if (mapA != null) {
            this.f31853f = Math.min(Math.max(size(), 3), 1073741823);
            mapA.clear();
            this.f31849b = null;
            this.f31854g = 0;
            return;
        }
        Object[] objArr = this.f31851d;
        objArr.getClass();
        Arrays.fill(objArr, 0, this.f31854g, (Object) null);
        Object[] objArr2 = this.f31852e;
        objArr2.getClass();
        Arrays.fill(objArr2, 0, this.f31854g, (Object) null);
        Object obj = this.f31849b;
        obj.getClass();
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        int[] iArr = this.f31850c;
        iArr.getClass();
        Arrays.fill(iArr, 0, this.f31854g, 0);
        this.f31854g = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapA = a();
        if (mapA != null) {
            return mapA.containsKey(obj);
        }
        return f(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapA = a();
        if (mapA != null) {
            return mapA.containsValue(obj);
        }
        for (int i11 = 0; i11 < this.f31854g; i11++) {
            Object[] objArr = this.f31852e;
            objArr.getClass();
            if (na.yc.a(obj, objArr[i11])) {
                return true;
            }
        }
        return false;
    }

    public final boolean d() {
        return this.f31849b == null;
    }

    public final int e() {
        return (1 << (this.f31853f & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        b bVar = this.f31856i;
        if (bVar == null) {
            bVar = new b(this, 0);
            this.f31856i = bVar;
        }
        return bVar;
    }

    public final int f(Object obj) {
        if (d()) {
            return -1;
        }
        int iA = na.vc.a(obj);
        int iE = e();
        Object obj2 = this.f31849b;
        obj2.getClass();
        int iB = na.uc.b(iA & iE, obj2);
        if (iB != 0) {
            int i11 = ~iE;
            int i12 = iA & i11;
            do {
                int i13 = iB - 1;
                int[] iArr = this.f31850c;
                iArr.getClass();
                int i14 = iArr[i13];
                if ((i14 & i11) == i12) {
                    Object[] objArr = this.f31851d;
                    objArr.getClass();
                    if (na.yc.a(obj, objArr[i13])) {
                        return i13;
                    }
                }
                iB = i14 & iE;
            } while (iB != 0);
        }
        return -1;
    }

    public final int g(int i11, int i12, int i13, int i14) {
        int i15 = i12 - 1;
        Object objC = na.uc.c(i12);
        if (i14 != 0) {
            na.uc.d(i13 & i15, i14 + 1, objC);
        }
        Object obj = this.f31849b;
        obj.getClass();
        int[] iArr = this.f31850c;
        iArr.getClass();
        for (int i16 = 0; i16 <= i11; i16++) {
            int iB = na.uc.b(i16, obj);
            while (iB != 0) {
                int i17 = iB - 1;
                int i18 = iArr[i17];
                int i19 = ((~i11) & i18) | i16;
                int i21 = i19 & i15;
                int iB2 = na.uc.b(i21, objC);
                na.uc.d(i21, iB, objC);
                iArr[i17] = ((~i15) & i19) | (iB2 & i15);
                iB = i18 & i11;
            }
        }
        this.f31849b = objC;
        this.f31853f = ((32 - Integer.numberOfLeadingZeros(i15)) & 31) | (this.f31853f & (-32));
        return i15;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapA = a();
        if (mapA != null) {
            return mapA.get(obj);
        }
        int iF = f(obj);
        if (iF == -1) {
            return null;
        }
        Object[] objArr = this.f31852e;
        objArr.getClass();
        return objArr[iF];
    }

    public final Object h(Object obj) {
        if (!d()) {
            int iE = e();
            Object obj2 = this.f31849b;
            obj2.getClass();
            int[] iArr = this.f31850c;
            iArr.getClass();
            Object[] objArr = this.f31851d;
            objArr.getClass();
            int iA = na.uc.a(obj, null, iE, obj2, iArr, objArr, null);
            if (iA != -1) {
                Object[] objArr2 = this.f31852e;
                objArr2.getClass();
                Object obj3 = objArr2[iA];
                b(iA, iE);
                this.f31854g--;
                this.f31853f += 32;
                return obj3;
            }
        }
        return k;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        b bVar = this.f31855h;
        if (bVar == null) {
            bVar = new b(this, 1);
            this.f31855h = bVar;
        }
        return bVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i11;
        int i12 = 32;
        if (d()) {
            if (!d()) {
                throw new IllegalStateException("Arrays already allocated");
            }
            int i13 = this.f31853f;
            int iMax = Math.max(i13 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.f31849b = na.uc.c(iMax2);
            this.f31853f = ((32 - Integer.numberOfLeadingZeros(iMax2 - 1)) & 31) | (this.f31853f & (-32));
            this.f31850c = new int[i13];
            this.f31851d = new Object[i13];
            this.f31852e = new Object[i13];
        }
        Map mapA = a();
        if (mapA != null) {
            return mapA.put(obj, obj2);
        }
        int[] iArr = this.f31850c;
        iArr.getClass();
        Object[] objArr = this.f31851d;
        objArr.getClass();
        Object[] objArr2 = this.f31852e;
        objArr2.getClass();
        int i14 = this.f31854g;
        int i15 = i14 + 1;
        int iA = na.vc.a(obj);
        int iE = e();
        int i16 = iA & iE;
        Object obj3 = this.f31849b;
        obj3.getClass();
        int iB = na.uc.b(i16, obj3);
        if (iB == 0) {
            if (i15 > iE) {
                iE = g(iE, (iE + 1) * (iE < 32 ? 4 : 2), iA, i14);
            } else {
                Object obj4 = this.f31849b;
                obj4.getClass();
                na.uc.d(i16, i15, obj4);
            }
            i11 = 1;
        } else {
            int i17 = ~iE;
            int i18 = iA & i17;
            int i19 = 0;
            while (true) {
                int i21 = iB - 1;
                int i22 = iArr[i21];
                i11 = 1;
                int i23 = i22 & i17;
                int i24 = i12;
                if (i23 == i18 && na.yc.a(obj, objArr[i21])) {
                    Object obj5 = objArr2[i21];
                    objArr2[i21] = obj2;
                    return obj5;
                }
                int i25 = i22 & iE;
                int i26 = i19 + 1;
                if (i25 == 0) {
                    if (i26 < 9) {
                        if (i15 <= iE) {
                            iArr[i21] = (i15 & iE) | i23;
                            break;
                        }
                        iE = g(iE, (iE + 1) * (iE < i24 ? 4 : 2), iA, i14);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(e() + 1, 1.0f);
                    int i27 = isEmpty() ? -1 : 0;
                    while (i27 >= 0) {
                        Object[] objArr3 = this.f31851d;
                        objArr3.getClass();
                        Object obj6 = objArr3[i27];
                        Object[] objArr4 = this.f31852e;
                        objArr4.getClass();
                        linkedHashMap.put(obj6, objArr4[i27]);
                        int i28 = i27 + 1;
                        i27 = i28 < this.f31854g ? i28 : -1;
                    }
                    this.f31849b = linkedHashMap;
                    this.f31850c = null;
                    this.f31851d = null;
                    this.f31852e = null;
                    this.f31853f += 32;
                    return linkedHashMap.put(obj, obj2);
                }
                i19 = i26;
                iB = i25;
                i12 = i24;
            }
        }
        int[] iArr2 = this.f31850c;
        iArr2.getClass();
        int length = iArr2.length;
        if (i15 > length) {
            int i29 = i11;
            int iMin = Math.min(1073741823, (Math.max(i29, length >>> 1) + length) | i29);
            if (iMin != length) {
                int[] iArr3 = this.f31850c;
                iArr3.getClass();
                this.f31850c = Arrays.copyOf(iArr3, iMin);
                Object[] objArr5 = this.f31851d;
                objArr5.getClass();
                this.f31851d = Arrays.copyOf(objArr5, iMin);
                Object[] objArr6 = this.f31852e;
                objArr6.getClass();
                this.f31852e = Arrays.copyOf(objArr6, iMin);
            }
        }
        int i31 = (~iE) & iA;
        int[] iArr4 = this.f31850c;
        iArr4.getClass();
        iArr4[i14] = i31;
        Object[] objArr7 = this.f31851d;
        objArr7.getClass();
        objArr7[i14] = obj;
        Object[] objArr8 = this.f31852e;
        objArr8.getClass();
        objArr8[i14] = obj2;
        this.f31854g = i15;
        this.f31853f += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapA = a();
        if (mapA != null) {
            return mapA.remove(obj);
        }
        Object objH = h(obj);
        if (objH == k) {
            objH = null;
        }
        return objH;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapA = a();
        return mapA != null ? mapA.size() : this.f31854g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        com.google.android.gms.internal.mlkit_vision_digital_ink.s3 s3Var = this.f31857j;
        if (s3Var == null) {
            s3Var = new com.google.android.gms.internal.mlkit_vision_digital_ink.s3(3, this);
            this.f31857j = s3Var;
        }
        return s3Var;
    }
}
