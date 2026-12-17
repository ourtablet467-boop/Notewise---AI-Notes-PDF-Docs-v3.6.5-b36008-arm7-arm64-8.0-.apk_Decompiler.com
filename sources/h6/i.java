package h6;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import uc.c1;
import uc.f1;
import uc.g4;
import uc.h1;
import uc.i3;
import uc.l1;
import uc.n1;
import uc.r0;
import uc.w0;
import uc.y1;
import uc.z3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMap f22094a = new LinkedHashMap();

    public y1 a() {
        l1 g4Var;
        LinkedHashMap linkedHashMap = this.f22094a;
        if (linkedHashMap == null) {
            return r0.f41297g;
        }
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        if (setEntrySet.isEmpty()) {
            return r0.f41297g;
        }
        Map.Entry[] entryArr = new Map.Entry[setEntrySet.size()];
        int size = 0;
        int i11 = 0;
        for (Map.Entry entry : setEntrySet) {
            Object key = entry.getKey();
            f1 f1VarG = ((c1) entry.getValue()).g();
            int i12 = i11 + 1;
            if (i12 > entryArr.length) {
                entryArr = (Map.Entry[]) Arrays.copyOf(entryArr, w0.c(entryArr.length, i12));
            }
            entryArr[i11] = new n1(key, f1VarG);
            size += f1VarG.size();
            i11 = i12;
        }
        if (i11 == 0) {
            g4Var = z3.f41363i;
        } else if (i11 != 1) {
            g4Var = z3.u(i11, entryArr, true);
        } else {
            Map.Entry entry2 = entryArr[0];
            Objects.requireNonNull(entry2);
            g4Var = new g4(entry2.getKey(), entry2.getValue());
        }
        return new h1(g4Var, size);
    }

    public int b(Iterable iterable) {
        if (iterable instanceof Collection) {
            return Math.max(4, ((Collection) iterable).size());
        }
        return 4;
    }

    public w0 c(int i11) {
        return f1.l(i11);
    }

    public void d(Object obj, Object obj2) {
        uc.c0.g(obj, obj2);
        LinkedHashMap linkedHashMap = this.f22094a;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            this.f22094a = linkedHashMap;
        }
        w0 w0VarC = (w0) linkedHashMap.get(obj);
        if (w0VarC == null) {
            w0VarC = c(4);
            LinkedHashMap linkedHashMap2 = this.f22094a;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.f22094a = linkedHashMap2;
            }
            linkedHashMap2.put(obj, w0VarC);
        }
        w0VarC.a(obj2);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void e(Iterable iterable, Object obj) {
        if (obj != null) {
            Iterator it = iterable.iterator();
            if (it.hasNext()) {
                LinkedHashMap linkedHashMap = this.f22094a;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                    this.f22094a = linkedHashMap;
                }
                w0 w0VarC = (w0) linkedHashMap.get(obj);
                if (w0VarC == null) {
                    w0VarC = c(b(iterable));
                    LinkedHashMap linkedHashMap2 = this.f22094a;
                    if (linkedHashMap2 == null) {
                        linkedHashMap2 = new LinkedHashMap();
                        this.f22094a = linkedHashMap2;
                    }
                    linkedHashMap2.put(obj, w0VarC);
                }
                while (it.hasNext()) {
                    Object next = it.next();
                    uc.c0.g(obj, next);
                    w0VarC.a(next);
                }
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("null key in entry: null=");
        Iterator it2 = iterable.iterator();
        StringBuilder sb3 = new StringBuilder("[");
        boolean z5 = true;
        while (true) {
            boolean z11 = z5;
            if (!it2.hasNext()) {
                sb3.append(']');
                sb2.append(sb3.toString());
                throw new NullPointerException(sb2.toString());
            }
            if (!z11) {
                sb3.append(", ");
            }
            sb3.append(it2.next());
            z5 = false;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void f(HashMap values) {
        Object[] objArr;
        Intrinsics.checkNotNullParameter(values, "values");
        for (Map.Entry entry : values.entrySet()) {
            String key = (String) entry.getKey();
            Object value = entry.getValue();
            Intrinsics.checkNotNullParameter(key, "key");
            LinkedHashMap linkedHashMap = this.f22094a;
            if (value == null) {
                value = null;
            } else {
                i50.c orCreateKotlinClass = Reflection.getOrCreateKotlinClass(value.getClass());
                if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE)) && !Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE)) && !Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE)) && !Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE)) && !Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE)) && !Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE)) && !Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class)) && !Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean[].class)) && !Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte[].class)) && !Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer[].class)) && !Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long[].class)) && !Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float[].class)) && !Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double[].class))) {
                    if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String[].class))) {
                        int i11 = 0;
                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(boolean[].class))) {
                            boolean[] zArr = (boolean[]) value;
                            int i12 = k.f22105a;
                            int length = zArr.length;
                            objArr = new Boolean[length];
                            while (i11 < length) {
                                objArr[i11] = Boolean.valueOf(zArr[i11]);
                                i11++;
                            }
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(byte[].class))) {
                            byte[] bArr = (byte[]) value;
                            int i13 = k.f22105a;
                            int length2 = bArr.length;
                            objArr = new Byte[length2];
                            while (i11 < length2) {
                                objArr[i11] = Byte.valueOf(bArr[i11]);
                                i11++;
                            }
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(int[].class))) {
                            int[] iArr = (int[]) value;
                            int i14 = k.f22105a;
                            int length3 = iArr.length;
                            objArr = new Integer[length3];
                            while (i11 < length3) {
                                objArr[i11] = Integer.valueOf(iArr[i11]);
                                i11++;
                            }
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(long[].class))) {
                            long[] jArr = (long[]) value;
                            int i15 = k.f22105a;
                            int length4 = jArr.length;
                            objArr = new Long[length4];
                            while (i11 < length4) {
                                objArr[i11] = Long.valueOf(jArr[i11]);
                                i11++;
                            }
                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(float[].class))) {
                            float[] fArr = (float[]) value;
                            int i16 = k.f22105a;
                            int length5 = fArr.length;
                            objArr = new Float[length5];
                            while (i11 < length5) {
                                objArr[i11] = Float.valueOf(fArr[i11]);
                                i11++;
                            }
                        } else {
                            if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(double[].class))) {
                                throw new IllegalArgumentException("Key " + key + " has invalid type " + orCreateKotlinClass);
                            }
                            double[] dArr = (double[]) value;
                            int i17 = k.f22105a;
                            int length6 = dArr.length;
                            objArr = new Double[length6];
                            while (i11 < length6) {
                                objArr[i11] = Double.valueOf(dArr[i11]);
                                i11++;
                            }
                        }
                        value = objArr;
                    }
                }
            }
            linkedHashMap.put(key, value);
        }
    }

    public void g(i3 i3Var) {
        for (Map.Entry entry : i3Var.a().entrySet()) {
            e((Iterable) entry.getValue(), entry.getKey());
        }
    }
}
