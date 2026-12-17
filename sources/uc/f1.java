package uc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class f1 extends x0 implements List, RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f41183c = 0;

    public static f1 A(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        Object[] objArr = {obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8};
        c0.f(objArr, 8);
        return h(objArr, 8);
    }

    public static f1 C(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        tc.b.f(objArr.length <= 2147483635, "the total number of elements must fit in an int");
        int length = objArr.length + 12;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        c0.f(objArr2, length);
        return h(objArr2, length);
    }

    public static f1 F(Comparator comparator, List list) {
        List list2;
        comparator.getClass();
        if (list instanceof Collection) {
            list2 = list;
        } else {
            Iterator it = list.iterator();
            ArrayList arrayList = new ArrayList();
            c0.b(arrayList, it);
            list2 = arrayList;
        }
        Object[] array = list2.toArray();
        c0.f(array, array.length);
        Arrays.sort(array, comparator);
        return h(array, array.length);
    }

    public static f1 h(Object[] objArr, int i11) {
        if (i11 == 0) {
            return w3.f41348e;
        }
        if (i11 != 1) {
            if (i11 < objArr.length) {
                objArr = Arrays.copyOf(objArr, i11);
            }
            return new w3(objArr);
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        return new d1(obj);
    }

    public static c1 k() {
        return new c1(4);
    }

    public static c1 l(int i11) {
        c0.h(i11, "expectedSize");
        return new c1(i11);
    }

    public static f1 m(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return n((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return w3.f41348e;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return new d1(next);
        }
        c1 c1Var = new c1(4);
        c1Var.d(next);
        while (it.hasNext()) {
            c1Var.d(it.next());
        }
        return c1Var.g();
    }

    public static f1 n(Collection collection) {
        if (!(collection instanceof x0)) {
            Object[] array = collection.toArray();
            c0.f(array, array.length);
            return h(array, array.length);
        }
        f1 f1VarA = ((x0) collection).a();
        if (f1VarA.f()) {
            Object[] array2 = f1VarA.toArray(x0.f41351b);
            f1VarA = h(array2, array2.length);
        }
        return f1VarA;
    }

    public static f1 o(Object[] objArr) {
        int length = objArr.length;
        if (length == 0) {
            return w3.f41348e;
        }
        if (length == 1) {
            return new d1(objArr[0]);
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        c0.f(objArr2, objArr2.length);
        return h(objArr2, objArr2.length);
    }

    public static f1 q(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        c0.f(objArr, 2);
        return h(objArr, 2);
    }

    public static f1 r(Object obj, Object obj2, Object obj3) {
        Object[] objArr = {obj, obj2, obj3};
        c0.f(objArr, 3);
        return h(objArr, 3);
    }

    public static f1 u(Object obj, Object obj2, Object obj3, Object obj4) {
        Object[] objArr = {obj, obj2, obj3, obj4};
        c0.f(objArr, 4);
        return h(objArr, 4);
    }

    public static f1 v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Object[] objArr = {obj, obj2, obj3, obj4, obj5};
        c0.f(objArr, 5);
        return h(objArr, 5);
    }

    public static f1 x(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Object[] objArr = {obj, obj2, obj3, obj4, obj5, obj6};
        c0.f(objArr, 6);
        return h(objArr, 6);
    }

    public static f1 y(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        Object[] objArr = {obj, obj2, obj3, obj4, obj5, obj6, obj7};
        c0.f(objArr, 7);
        return h(objArr, 7);
    }

    public f1 E() {
        return size() <= 1 ? this : new d1(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public f1 subList(int i11, int i12) {
        tc.b.m(i11, i12, size());
        int i13 = i12 - i11;
        if (i13 == size()) {
            return this;
        }
        if (i13 == 0) {
            return w3.f41348e;
        }
        return i13 == 1 ? new d1(get(i11)) : H(i11, i12);
    }

    public f1 H(int i11, int i12) {
        return new e1(this, i11, i12 - i11);
    }

    @Override // uc.x0
    public final f1 a() {
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.List
    public final void add(int i11, Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.List
    public final boolean addAll(int i11, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // uc.x0
    public int b(Object[] objArr, int i11) {
        int size = size();
        for (int i12 = 0; i12 < size; i12++) {
            objArr[i11 + i12] = get(i12);
        }
        return i11 + size;
    }

    @Override // uc.x0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = iterator();
                        Iterator it2 = list.iterator();
                        while (it.hasNext()) {
                            if (it2.hasNext() && tc.b.r(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i11 = 0; i11 < size; i11++) {
                        if (tc.b.r(get(i11), list.get(i11))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer consumer) {
        consumer.getClass();
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            consumer.accept(get(i11));
        }
    }

    @Override // uc.x0
    /* JADX INFO: renamed from: g */
    public e5 iterator() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i11 = 1;
        for (int i12 = 0; i12 < size; i12++) {
            i11 = ~(~(get(i12).hashCode() + (i11 * 31)));
        }
        return i11;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (obj.equals(get(i11))) {
                return i11;
            }
        }
        return -1;
    }

    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public a listIterator(int i11) {
        return new b1(this, size(), i11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.List
    public final Object remove(int i11) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.List
    public final Object set(int i11, Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException();
    }

    @Override // uc.x0, java.util.Collection, java.lang.Iterable, java.util.Set
    public Spliterator spliterator() {
        return c0.y(size(), 1296, new aw.b0(this, 8), null);
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }
}
