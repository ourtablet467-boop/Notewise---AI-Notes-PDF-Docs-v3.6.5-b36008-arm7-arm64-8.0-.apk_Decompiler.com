package uc;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z3 extends l1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final z3 f41363i = new z3(l1.f41237e, null, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Map.Entry[] f41364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient n1[] f41365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f41366h;

    public z3(Map.Entry[] entryArr, n1[] n1VarArr, int i11) {
        this.f41364f = entryArr;
        this.f41365g = n1VarArr;
        this.f41366h = i11;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static l1 u(int i11, Map.Entry[] entryArr, boolean z5) {
        n1 n1Var;
        tc.b.l(i11, entryArr.length);
        if (i11 == 0) {
            return f41363i;
        }
        try {
            return v(i11, entryArr, z5);
        } catch (x3 unused) {
            HashMap mapD = c0.D(i11);
            HashMap map = null;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Map.Entry entry = entryArr[i13];
                Objects.requireNonNull(entry);
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (entry instanceof n1) {
                    n1Var = (n1) entry;
                    if (n1Var instanceof m1) {
                        n1Var = new n1(key, value);
                    }
                } else {
                    n1Var = new n1(key, value);
                }
                entryArr[i13] = n1Var;
                Object obj = n1Var.f41356b;
                Object value2 = n1Var.getValue();
                Object objPut = mapD.put(obj, value2);
                if (objPut != null) {
                    if (z5) {
                        throw l1.d(entryArr[i13], entryArr[i13].getKey() + "=" + objPut);
                    }
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put(obj, value2);
                    i12++;
                }
            }
            if (map != null) {
                Map.Entry[] entryArr2 = new Map.Entry[i11 - i12];
                int i14 = 0;
                for (int i15 = 0; i15 < i11; i15++) {
                    Map.Entry entry2 = entryArr[i15];
                    Objects.requireNonNull(entry2);
                    Object key2 = entry2.getKey();
                    if (map.containsKey(key2)) {
                        Object obj2 = map.get(key2);
                        if (obj2 != null) {
                            n1 n1Var2 = new n1(key2, obj2);
                            map.put(key2, null);
                            entry2 = n1Var2;
                            entryArr2[i14] = entry2;
                            i14++;
                        }
                    } else {
                        entryArr2[i14] = entry2;
                        i14++;
                    }
                }
                entryArr = entryArr2;
            }
            return new u2(mapD, f1.h(entryArr, i11));
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0096  */
    public static l1 v(int i11, Map.Entry[] entryArr, boolean z5) throws x3 {
        n1 n1Var;
        Map.Entry[] entryArr2 = i11 == entryArr.length ? entryArr : new n1[i11];
        int i12 = c0.i(1.2d, i11);
        n1[] n1VarArr = new n1[i12];
        int i13 = i12 - 1;
        IdentityHashMap identityHashMap = null;
        int i14 = 0;
        for (int i15 = i11 - 1; i15 >= 0; i15--) {
            Map.Entry entry = entryArr[i15];
            Objects.requireNonNull(entry);
            Object key = entry.getKey();
            Object value = entry.getValue();
            c0.g(key, value);
            int iJ = c0.J(key.hashCode()) & i13;
            n1 n1Var2 = n1VarArr[iJ];
            n1 m1Var = n1Var2;
            int i16 = 0;
            while (true) {
                if (m1Var == null) {
                    m1Var = null;
                    break;
                }
                if (m1Var.f41356b.equals(key)) {
                    if (!z5) {
                        break;
                    }
                    throw l1.d(m1Var, key + "=" + value);
                }
                int i17 = i16 + 1;
                if (i17 > 8) {
                    throw new x3();
                }
                m1Var = m1Var.a();
                i16 = i17;
            }
            if (m1Var == null) {
                if (n1Var2 == null) {
                    if (entry instanceof n1) {
                        n1Var = (n1) entry;
                        if (n1Var instanceof m1) {
                            n1Var = new n1(key, value);
                        }
                    } else {
                        n1Var = new n1(key, value);
                    }
                    m1Var = n1Var;
                } else {
                    m1Var = new m1(key, value, n1Var2);
                }
                n1VarArr[iJ] = m1Var;
            } else {
                if (identityHashMap == null) {
                    identityHashMap = new IdentityHashMap();
                }
                identityHashMap.put(m1Var, Boolean.TRUE);
                i14++;
                if (entryArr2 == entryArr) {
                    entryArr2 = (Map.Entry[]) entryArr2.clone();
                }
            }
            entryArr2[i15] = m1Var;
        }
        if (identityHashMap != null) {
            int i18 = i11 - i14;
            Map.Entry[] entryArr3 = new n1[i18];
            int i19 = 0;
            for (int i21 = 0; i21 < i11; i21++) {
                Map.Entry entry2 = entryArr2[i21];
                Boolean bool = (Boolean) identityHashMap.get(entry2);
                if (bool == null) {
                    entryArr3[i19] = entry2;
                    i19++;
                } else if (bool.booleanValue()) {
                    identityHashMap.put(entry2, Boolean.FALSE);
                    entryArr3[i19] = entry2;
                    i19++;
                }
            }
            if (c0.i(1.2d, i18) != i12) {
                return v(i18, entryArr3, true);
            }
            entryArr2 = entryArr3;
        }
        return new z3(entryArr2, n1VarArr, i13);
    }

    @Override // uc.l1
    public final h2 f() {
        Map.Entry[] entryArr = this.f41364f;
        return new o1(f1.h(entryArr, entryArr.length), this);
    }

    @Override // java.util.Map
    public final void forEach(BiConsumer biConsumer) {
        biConsumer.getClass();
        for (Map.Entry entry : this.f41364f) {
            biConsumer.accept(entry.getKey(), entry.getValue());
        }
    }

    @Override // uc.l1
    public final h2 g() {
        return new r1(this, 2);
    }

    @Override // uc.l1, java.util.Map
    public final Object get(Object obj) {
        n1[] n1VarArr;
        if (obj != null && (n1VarArr = this.f41365g) != null) {
            for (n1 n1VarA = n1VarArr[c0.J(obj.hashCode()) & this.f41366h]; n1VarA != null; n1VarA = n1VarA.a()) {
                if (obj.equals(n1VarA.f41356b)) {
                    return n1VarA.f41357c;
                }
            }
        }
        return null;
    }

    @Override // uc.l1
    public final x0 h() {
        return new y3(this);
    }

    @Override // java.util.Map
    public final int size() {
        return this.f41364f.length;
    }
}
