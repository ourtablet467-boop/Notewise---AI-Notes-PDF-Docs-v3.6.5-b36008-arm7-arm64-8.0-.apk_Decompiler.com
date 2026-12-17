package uc;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedSet;
import java.util.Spliterator;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.stream.IntStream;
import oa.uc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f41139b = 2;

    public static t4 A(List list, Object obj) {
        return list instanceof RandomAccess ? new w4(list, obj) : new t4(list, obj);
    }

    public static e0 B(Spliterator spliterator, Function function) {
        spliterator.getClass();
        function.getClass();
        return new e0(spliterator, function);
    }

    public static ArrayList C(Object... objArr) {
        int length = objArr.length;
        h(length, "arraySize");
        ArrayList arrayList = new ArrayList(uc.d(((long) length) + 5 + ((long) (length / 10))));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static HashMap D(int i11) {
        return new HashMap(e(i11));
    }

    public static HashSet E(int i11) {
        return new HashSet(e(i11));
    }

    public static x2 F(int i11, List list) {
        list.getClass();
        tc.b.e(i11 > 0);
        return list instanceof RandomAccess ? new y2(i11, list) : new x2(i11, list);
    }

    public static boolean G(Set set, Collection collection) {
        collection.getClass();
        if (collection instanceof o3) {
            collection = ((o3) collection).t();
        }
        boolean zRemove = false;
        if (!(collection instanceof Set) || collection.size() <= set.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                zRemove |= set.remove(it.next());
            }
            return zRemove;
        }
        Iterator it2 = set.iterator();
        while (true) {
            while (it2.hasNext()) {
                if (collection.contains(it2.next())) {
                    it2.remove();
                    zRemove = true;
                }
            }
            return zRemove;
        }
    }

    public static List H(List list) {
        if (list instanceof f1) {
            return ((f1) list).E();
        }
        if (list instanceof b3) {
            return ((b3) list).f41134b;
        }
        return list instanceof RandomAccess ? new z2(list) : new b3(list);
    }

    public static Object I(Map map, Object obj) {
        map.getClass();
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    public static int J(int i11) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i11) * (-862048943)), 15)) * 461845907);
    }

    public static AbstractList K(List list, tc.k kVar) {
        return list instanceof RandomAccess ? new pa.r(list, kVar) : new pa.s(list, kVar);
    }

    public static s4 a(Object obj, Collection collection) {
        if (collection instanceof SortedSet) {
            return new y4((SortedSet) collection, obj);
        }
        if (collection instanceof Set) {
            return new x4((Set) collection, obj);
        }
        return collection instanceof List ? A((List) collection, obj) : new s4(collection, obj);
    }

    public static boolean b(Collection collection, Iterator it) {
        collection.getClass();
        it.getClass();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static int e(int i11) {
        if (i11 < 3) {
            h(i11, "expectedSize");
            return i11 + 1;
        }
        if (i11 < 1073741824) {
            return (int) Math.ceil(((double) i11) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void f(Object[] objArr, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (objArr[i12] == null) {
                throw new NullPointerException(n2.q.g(i12, "at index "));
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static void g(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException(a2.b.i(obj2, "null key in entry: null="));
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void h(int i11, String str) {
        if (i11 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i11);
    }

    public static int i(double d11, int i11) {
        int iMax = Math.max(i11, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax <= ((int) (d11 * ((double) iHighestOneBit)))) {
            return iHighestOneBit;
        }
        int i12 = iHighestOneBit << 1;
        if (i12 > 0) {
            return i12;
        }
        return 1073741824;
    }

    public static boolean j(Iterator it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean n(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size() && set.containsAll(set2)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static boolean o(o3 o3Var, Object obj) {
        if (obj != o3Var) {
            if (obj instanceof o3) {
                o3 o3Var2 = (o3) obj;
                if (o3Var.size() == o3Var2.size() && o3Var.entrySet().size() == o3Var2.entrySet().size()) {
                    for (q3 q3Var : o3Var2.entrySet()) {
                        if (o3Var.z(q3Var.b()) != q3Var.a()) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static e4 p(Set set, tc.p pVar) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof e4)) {
                return new f4(set2, pVar);
            }
            e4 e4Var = (e4) set2;
            tc.p pVar2 = e4Var.f41177c;
            pVar2.getClass();
            return new f4((SortedSet) e4Var.f41176b, new tc.q(Arrays.asList(pVar2, pVar)));
        }
        if (!(set instanceof e4)) {
            set.getClass();
            return new e4(set, pVar);
        }
        e4 e4Var2 = (e4) set;
        tc.p pVar3 = e4Var2.f41177c;
        pVar3.getClass();
        return new e4(e4Var2.f41176b, new tc.q(Arrays.asList(pVar3, pVar)));
    }

    public static j0 q(Spliterator spliterator, Function function, int i11, long j11) {
        boolean z5 = false;
        tc.b.f((i11 & 16384) == 0, "flatMap does not support SUBSIZED characteristic");
        if ((i11 & 4) == 0) {
            z5 = true;
        }
        tc.b.f(z5, "flatMap does not support SORTED characteristic");
        spliterator.getClass();
        return new j0(null, spliterator, function, i11, j11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Object r(int i11, Object obj, List list) {
        list.getClass();
        if (i11 < 0) {
            throw new IndexOutOfBoundsException(a2.b.f(i11, "position (", ") must not be negative"));
        }
        if (list instanceof List) {
            List list2 = list;
            if (i11 < list2.size()) {
                return list2.get(i11);
            }
        } else {
            Iterator it = list.iterator();
            it.getClass();
            tc.b.f(i11 >= 0, "numberToAdvance must be nonnegative");
            for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
                it.next();
            }
            if (it.hasNext()) {
                return it.next();
            }
        }
        return obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Object s(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return a2.b.d(1, list);
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    public static Object t(List list) {
        Iterator it;
        Object next;
        if (!(list instanceof Collection)) {
            it = list.iterator();
            if (it.hasNext()) {
                do {
                    next = it.next();
                } while (it.hasNext());
                return next;
            }
        } else if (!list.isEmpty()) {
            if (list instanceof List) {
                return a2.b.d(1, list);
            }
            it = list.iterator();
            if (it.hasNext()) {
                do {
                    next = it.next();
                } while (it.hasNext());
                return next;
            }
        }
        return null;
    }

    public static Object u(Iterator it, String str) {
        return it.hasNext() ? it.next() : str;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Object v(Collection collection) {
        Iterator it = collection.iterator();
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb2 = new StringBuilder("expected one element but was: <");
        sb2.append(next);
        for (int i11 = 0; i11 < 4 && it.hasNext(); i11++) {
            sb2.append(", ");
            sb2.append(it.next());
        }
        if (it.hasNext()) {
            sb2.append(", ...");
        }
        sb2.append('>');
        throw new IllegalArgumentException(sb2.toString());
    }

    public static boolean w(Comparator comparator, Collection collection) {
        Comparator comparator2;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            comparator2 = ((SortedSet) collection).comparator();
            if (comparator2 == null) {
                comparator2 = s3.f41312c;
            }
            return comparator.equals(comparator2);
        }
        if (!(collection instanceof h4)) {
            return false;
        }
        comparator2 = ((h4) collection).comparator();
        return comparator.equals(comparator2);
    }

    public static int x(Set set) {
        Iterator it = set.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i11 = ~(~(i11 + (next != null ? next.hashCode() : 0)));
        }
        return i11;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Spliterator$OfInt] */
    public static h0 y(int i11, int i12, IntFunction intFunction, Comparator comparator) {
        if (comparator != null) {
            tc.b.e((i12 & 4) != 0);
        }
        return new h0(IntStream.range(0, i11).spliterator(), intFunction, i12, comparator);
    }

    public static com.google.protobuf.c1 z(Set set, h2 h2Var) {
        tc.b.k(set, "set1");
        tc.b.k(h2Var, "set2");
        return new com.google.protobuf.c1(set, h2Var);
    }

    public abstract Object k();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public String toString() {
        switch (this.f41139b) {
            case 2:
                return k().toString();
            default:
                return super.toString();
        }
    }
}
