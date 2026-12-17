package uc;

import android.widget.FrameLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;
import java.util.Spliterator;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class l1 implements Map, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map.Entry[] f41237e = new Map.Entry[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient h2 f41238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient h2 f41239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient x0 f41240d;

    public static j1 a() {
        return new j1(4);
    }

    public static j1 b(int i11) {
        c0.h(i11, "expectedSize");
        return new j1(i11);
    }

    public static IllegalArgumentException d(Map.Entry entry, String str) {
        return new IllegalArgumentException("Multiple entries with same key: " + entry + " and " + ((Object) str));
    }

    public static l1 e(Map map) {
        if ((map instanceof l1) && !(map instanceof SortedMap)) {
            return (l1) map;
        }
        if (map instanceof EnumMap) {
            EnumMap enumMap = new EnumMap((EnumMap) map);
            for (Map.Entry entry : enumMap.entrySet()) {
                c0.g(entry.getKey(), entry.getValue());
            }
            int size = enumMap.size();
            if (size == 0) {
                return z3.f41363i;
            }
            if (size != 1) {
                return new z0(enumMap);
            }
            Map.Entry entry2 = (Map.Entry) c0.v(enumMap.entrySet());
            return new g4((Enum) entry2.getKey(), entry2.getValue());
        }
        Collection collectionEntrySet = map.entrySet();
        if (collectionEntrySet == null) {
            Iterator it = collectionEntrySet.iterator();
            ArrayList arrayList = new ArrayList();
            c0.b(arrayList, it);
            collectionEntrySet = arrayList;
        }
        Map.Entry[] entryArr = (Map.Entry[]) collectionEntrySet.toArray(f41237e);
        int length = entryArr.length;
        if (length == 0) {
            return z3.f41363i;
        }
        if (length != 1) {
            return z3.u(entryArr.length, entryArr, true);
        }
        Map.Entry entry3 = entryArr[0];
        Objects.requireNonNull(entry3);
        return new g4(entry3.getKey(), entry3.getValue());
    }

    public static l1 m(Enum r11, FrameLayout frameLayout, Enum r12, FrameLayout frameLayout2, Enum r13, FrameLayout frameLayout3, Enum r14, FrameLayout frameLayout4, Enum r15, FrameLayout frameLayout5, Enum r16, FrameLayout frameLayout6) {
        return z3.u(6, new Map.Entry[]{new n1(r11, frameLayout), new n1(r12, frameLayout2), new n1(r13, frameLayout3), new n1(r14, frameLayout4), new n1(r15, frameLayout5), new n1(r16, frameLayout6)}, true);
    }

    public static l1 n(Enum r11, Object obj, Enum r12, Object obj2, Enum r13, Object obj3, Enum r14, Object obj4, Enum r15, Object obj5, Enum r16, Object obj6, Enum r17, Object obj7) {
        return z3.u(7, new Map.Entry[]{new n1(r11, obj), new n1(r12, obj2), new n1(r13, obj3), new n1(r14, obj4), new n1(r15, obj5), new n1(r16, obj6), new n1(r17, obj7)}, true);
    }

    public static l1 o(Object obj, Object obj2, Object obj3, Object obj4) {
        return z3.u(2, new Map.Entry[]{new n1(obj, obj2), new n1(obj3, obj4)}, true);
    }

    public static l1 p(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return z3.u(3, new Map.Entry[]{new n1(obj, obj2), new n1(obj3, obj4), new n1(obj5, obj6)}, true);
    }

    public static l1 q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        return z3.u(4, new Map.Entry[]{new n1(obj, obj2), new n1(obj3, obj4), new n1(obj5, obj6), new n1(obj7, obj8)}, true);
    }

    public static l1 r(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        return z3.u(5, new Map.Entry[]{new n1(obj, obj2), new n1(obj3, obj4), new n1(obj5, obj6), new n1(obj7, obj8), new n1(obj9, obj10)}, true);
    }

    public static Collector s(Function function, Function function2) {
        Collector collector = b0.f41128a;
        return Collector.of(new bt.f0(23), new bs.a(5, function, function2), new ev.o(2), new tv.j(8), new Collector.Characteristics[0]);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public abstract h2 f();

    public abstract h2 g();

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    public abstract x0 h();

    @Override // java.util.Map
    public final int hashCode() {
        return c0.x(entrySet());
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final h2 entrySet() {
        h2 h2VarF = this.f41238b;
        if (h2VarF == null) {
            h2VarF = f();
            this.f41238b = h2VarF;
        }
        return h2VarF;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public e5 j() {
        return new i1(entrySet().iterator());
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final h2 keySet() {
        h2 h2VarG = this.f41239c;
        if (h2VarG == null) {
            h2VarG = g();
            this.f41239c = h2VarG;
        }
        return h2VarG;
    }

    public Spliterator l() {
        return c0.B(entrySet().spliterator(), new tv.j(12));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException();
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
    public final Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public x0 values() {
        x0 x0VarH = this.f41240d;
        if (x0VarH == null) {
            x0VarH = h();
            this.f41240d = x0VarH;
        }
        return x0VarH;
    }

    public final String toString() {
        int size = size();
        c0.h(size, "size");
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb2.append('{');
        Iterator it = entrySet().iterator();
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

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }
}
