package ka;

import b3.i1;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import na.a1;
import na.y0;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l implements Map, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l f26211h = new l(null, new Object[0], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient i f26212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient j f26213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient k f26214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object f26215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Object[] f26216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f26217g;

    public l(Object obj, Object[] objArr, int i11) {
        this.f26215e = obj;
        this.f26216f = objArr;
        this.f26217g = i11;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object[]] */
    public static l a(int i11, Object[] objArr, i1 i1Var) {
        int iHighestOneBit;
        boolean z5;
        int i12;
        char c8;
        ?? r11;
        char c11;
        short[] sArr;
        boolean z11;
        int i13;
        ?? r16;
        boolean z12;
        ?? r12;
        Object[] objArr2;
        e eVar;
        boolean z13;
        int i14 = i11;
        Object[] objArrCopyOf = objArr;
        if (i14 == 0) {
            return f26211h;
        }
        e eVar2 = null;
        ?? r13 = 0;
        e eVar3 = null;
        e eVar4 = null;
        boolean z14 = false;
        int i15 = 1;
        if (i14 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            return new l(null, objArrCopyOf, 1);
        }
        y0.b(i14, objArrCopyOf.length >> 1);
        char c12 = 2;
        int iMax = Math.max(i14, 2);
        if (iMax < 751619276) {
            iHighestOneBit = Integer.highestOneBit(iMax - 1);
            do {
                iHighestOneBit += iHighestOneBit;
            } while (((double) iHighestOneBit) * 0.7d < iMax);
        } else {
            iHighestOneBit = 1073741824;
            if (iMax >= 1073741824) {
                throw new IllegalArgumentException("collection too large");
            }
        }
        if (i14 != 1) {
            int i16 = iHighestOneBit - 1;
            if (iHighestOneBit <= 128) {
                byte[] bArr = new byte[iHighestOneBit];
                Arrays.fill(bArr, (byte) -1);
                int i17 = 0;
                int i18 = 0;
                while (i17 < i14) {
                    int i19 = i18 + i18;
                    int i21 = i17 + i17;
                    Object obj = objArrCopyOf[i21];
                    Objects.requireNonNull(obj);
                    Object obj2 = objArrCopyOf[i21 ^ i15];
                    Objects.requireNonNull(obj2);
                    int iA = a1.a(obj.hashCode());
                    while (true) {
                        int i22 = iA & i16;
                        z11 = z14;
                        i13 = i15;
                        int i23 = bArr[i22] & MessagePack.Code.EXT_TIMESTAMP;
                        if (i23 == 255) {
                            bArr[i22] = (byte) i19;
                            if (i18 < i17) {
                                objArrCopyOf[i19] = obj;
                                objArrCopyOf[i19 ^ 1] = obj2;
                            }
                            i18++;
                            break;
                        }
                        if (obj.equals(objArrCopyOf[i23 == true ? 1 : 0])) {
                            int i24 = ~i23;
                            Object obj3 = objArrCopyOf[i24 == true ? 1 : 0];
                            Objects.requireNonNull(obj3);
                            e eVar5 = new e(obj, obj2, obj3);
                            objArrCopyOf[i24 == true ? 1 : 0] = obj2;
                            eVar3 = eVar5;
                            break;
                        }
                        iA = i22 + 1;
                        z14 = z11;
                        i15 = i13;
                    }
                    i17++;
                    z14 = z11;
                    i15 = i13;
                }
                z5 = z14;
                i12 = i15;
                if (i18 == i14) {
                    c8 = 2;
                    r11 = bArr;
                    r16 = z5;
                } else {
                    sArr = new Object[3];
                    sArr[z5 ? 1 : 0] = bArr;
                    sArr[i12] = Integer.valueOf(i18);
                    sArr[2] = eVar3;
                    r13 = sArr;
                    z13 = z5;
                }
            } else {
                z5 = false;
                i12 = 1;
                if (iHighestOneBit <= 32768) {
                    sArr = new short[iHighestOneBit];
                    Arrays.fill(sArr, (short) -1);
                    int i25 = 0;
                    for (int i26 = 0; i26 < i14; i26++) {
                        int i27 = i25 + i25;
                        int i28 = i26 + i26;
                        Object obj4 = objArrCopyOf[i28];
                        Objects.requireNonNull(obj4);
                        Object obj5 = objArrCopyOf[i28 ^ 1];
                        Objects.requireNonNull(obj5);
                        int iA2 = a1.a(obj4.hashCode());
                        while (true) {
                            int i29 = iA2 & i16;
                            char c13 = (char) sArr[i29];
                            if (c13 == 65535) {
                                sArr[i29] = (short) i27;
                                if (i25 < i26) {
                                    objArrCopyOf[i27] = obj4;
                                    objArrCopyOf[i27 ^ 1] = obj5;
                                }
                                i25++;
                                break;
                            }
                            if (obj4.equals(objArrCopyOf[c13])) {
                                int i31 = c13 ^ 1;
                                Object obj6 = objArrCopyOf[i31 == true ? 1 : 0];
                                Objects.requireNonNull(obj6);
                                e eVar6 = new e(obj4, obj5, obj6);
                                objArrCopyOf[i31 == true ? 1 : 0] = obj5;
                                eVar4 = eVar6;
                                break;
                            }
                            iA2 = i29 + 1;
                        }
                    }
                    if (i25 == i14) {
                        r13 = sArr;
                        z13 = z5;
                    } else {
                        r13 = new Object[]{sArr, Integer.valueOf(i25), eVar4};
                        z13 = z5;
                    }
                } else {
                    int[] iArr = new int[iHighestOneBit];
                    Arrays.fill(iArr, -1);
                    int i32 = 0;
                    int i33 = 0;
                    while (i32 < i14) {
                        int i34 = i33 + i33;
                        int i35 = i32 + i32;
                        Object obj7 = objArrCopyOf[i35];
                        Objects.requireNonNull(obj7);
                        Object obj8 = objArrCopyOf[i35 ^ 1];
                        Objects.requireNonNull(obj8);
                        int iA3 = a1.a(obj7.hashCode());
                        while (true) {
                            int i36 = iA3 & i16;
                            int i37 = iArr[i36];
                            if (i37 == -1) {
                                iArr[i36] = i34;
                                if (i33 < i32) {
                                    objArrCopyOf[i34] = obj7;
                                    objArrCopyOf[i34 ^ 1] = obj8;
                                }
                                i33++;
                                c11 = c12;
                                break;
                            }
                            c11 = c12;
                            if (obj7.equals(objArrCopyOf[i37])) {
                                int i38 = i37 ^ 1;
                                Object obj9 = objArrCopyOf[i38];
                                Objects.requireNonNull(obj9);
                                e eVar7 = new e(obj7, obj8, obj9);
                                objArrCopyOf[i38] = obj8;
                                eVar2 = eVar7;
                                break;
                            }
                            iA3 = i36 + 1;
                            c12 = c11;
                        }
                        i32++;
                        c12 = c11;
                    }
                    c8 = c12;
                    if (i33 == i14) {
                        r11 = iArr;
                        r16 = z5;
                    } else {
                        Object[] objArr3 = new Object[3];
                        objArr3[0] = iArr;
                        objArr3[1] = Integer.valueOf(i33);
                        objArr3[c8] = eVar2;
                        r11 = objArr3;
                        r16 = z5;
                    }
                }
            }
            z12 = r11 instanceof Object[];
            r12 = r11;
            if (z12) {
                objArr2 = (Object[]) r11;
                eVar = (e) objArr2[c8];
                if (i1Var != null) {
                    throw eVar.a();
                }
                i1Var.f2198e = eVar;
                Object obj10 = objArr2[r16];
                int iIntValue = ((Integer) objArr2[i12]).intValue();
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
                r12 = obj10;
                i14 = iIntValue;
            }
            return new l(r12, objArrCopyOf, i14);
        }
        Objects.requireNonNull(objArrCopyOf[0]);
        Objects.requireNonNull(objArrCopyOf[1]);
        z13 = false;
        i14 = 1;
        i12 = 1;
        c8 = 2;
        r11 = r13;
        r16 = z13;
        z12 = r11 instanceof Object[];
        r12 = r11;
        if (z12) {
            objArr2 = (Object[]) r11;
            eVar = (e) objArr2[c8];
            if (i1Var != null) {
                throw eVar.a();
            }
            i1Var.f2198e = eVar;
            Object obj11 = objArr2[r16];
            int iIntValue2 = ((Integer) objArr2[i12]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue2 + iIntValue2);
            r12 = obj11;
            i14 = iIntValue2;
        }
        return new l(r12, objArrCopyOf, i14);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        k kVar = this.f26214d;
        if (kVar == null) {
            kVar = new k(1, this.f26217g, this.f26216f);
            this.f26214d = kVar;
        }
        return kVar.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        i iVar = this.f26212b;
        if (iVar == null) {
            iVar = new i(this, this.f26216f, this.f26217g);
            this.f26212b = iVar;
        }
        return iVar;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj != null) {
            int i11 = this.f26217g;
            Object[] objArr = this.f26216f;
            if (i11 == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                }
            } else {
                Object obj4 = this.f26215e;
                if (obj4 != null) {
                    if (obj4 instanceof byte[]) {
                        byte[] bArr = (byte[]) obj4;
                        int length = bArr.length - 1;
                        int iA = a1.a(obj.hashCode());
                        while (true) {
                            int i12 = iA & length;
                            int i13 = bArr[i12] & MessagePack.Code.EXT_TIMESTAMP;
                            if (i13 == 255) {
                                break;
                            }
                            if (obj.equals(objArr[i13])) {
                                obj2 = objArr[i13 ^ 1];
                            } else {
                                iA = i12 + 1;
                            }
                        }
                    } else if (obj4 instanceof short[]) {
                        short[] sArr = (short[]) obj4;
                        int length2 = sArr.length - 1;
                        int iA2 = a1.a(obj.hashCode());
                        while (true) {
                            int i14 = iA2 & length2;
                            char c8 = (char) sArr[i14];
                            if (c8 != 65535) {
                                if (obj.equals(objArr[c8])) {
                                    obj2 = objArr[c8 ^ 1];
                                    break;
                                }
                                iA2 = i14 + 1;
                            }
                        }
                    } else {
                        int[] iArr = (int[]) obj4;
                        int length3 = iArr.length - 1;
                        int iA3 = a1.a(obj.hashCode());
                        while (true) {
                            int i15 = iA3 & length3;
                            int i16 = iArr[i15];
                            if (i16 == -1) {
                                break;
                            }
                            if (obj.equals(objArr[i16])) {
                                obj2 = objArr[i16 ^ 1];
                            } else {
                                iA3 = i15 + 1;
                            }
                        }
                    }
                }
                obj2 = null;
            }
            if (obj2 == null) {
                return null;
            }
            return obj2;
        }
        obj2 = null;
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        i iVar = this.f26212b;
        if (iVar == null) {
            iVar = new i(this, this.f26216f, this.f26217g);
            this.f26212b = iVar;
        }
        Iterator it = iVar.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        j jVar = this.f26213c;
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j(this, new k(0, this.f26217g, this.f26216f));
        this.f26213c = jVar2;
        return jVar2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f26217g;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String toString() {
        int i11 = this.f26217g;
        if (i11 < 0) {
            throw new IllegalArgumentException(n2.q.g(i11, "size cannot be negative but was: "));
        }
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) i11) * 8, 1073741824L));
        sb2.append('{');
        Iterator it = ((i) entrySet()).iterator();
        boolean z5 = true;
        while (true) {
            boolean z11 = z5;
            if (!it.hasNext()) {
                sb2.append('}');
                return sb2.toString();
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (!z11) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z5 = false;
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        k kVar = this.f26214d;
        if (kVar == null) {
            kVar = new k(1, this.f26217g, this.f26216f);
            this.f26214d = kVar;
        }
        return kVar;
    }
}
