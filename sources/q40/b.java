package q40;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;
import na.ee;
import na.fe;
import na.ge;
import na.of;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends p40.e implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f36470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f36473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f36474f;

    public b(Object[] backing, int i11, int i12, b bVar, c root) {
        Intrinsics.checkNotNullParameter(backing, "backing");
        Intrinsics.checkNotNullParameter(root, "root");
        this.f36470b = backing;
        this.f36471c = i11;
        this.f36472d = i12;
        this.f36473e = bVar;
        this.f36474f = root;
        ((AbstractList) this).modCount = ((AbstractList) root).modCount;
    }

    @Override // p40.e
    public final int a() {
        g();
        return this.f36472d;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h();
        g();
        f(this.f36471c + this.f36472d, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        h();
        g();
        int size = elements.size();
        e(this.f36471c + this.f36472d, elements, size);
        return size > 0;
    }

    @Override // p40.e
    public final Object b(int i11) {
        h();
        g();
        int i12 = this.f36472d;
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", i12, ", size: "));
        }
        return k(this.f36471c + i11);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        g();
        l(this.f36471c, this.f36472d);
    }

    public final void e(int i11, Collection collection, int i12) {
        ((AbstractList) this).modCount++;
        c cVar = this.f36474f;
        b bVar = this.f36473e;
        if (bVar != null) {
            bVar.e(i11, collection, i12);
        } else {
            c cVar2 = c.f36475e;
            cVar.e(i11, collection, i12);
        }
        this.f36470b = cVar.f36476b;
        this.f36472d += i12;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        g();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f36470b;
            int i11 = this.f36472d;
            if (i11 == list.size()) {
                for (int i12 = 0; i12 < i11; i12++) {
                    if (Intrinsics.areEqual(objArr[this.f36471c + i12], list.get(i12))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(int i11, Object obj) {
        ((AbstractList) this).modCount++;
        c cVar = this.f36474f;
        b bVar = this.f36473e;
        if (bVar != null) {
            bVar.f(i11, obj);
        } else {
            c cVar2 = c.f36475e;
            cVar.f(i11, obj);
        }
        this.f36470b = cVar.f36476b;
        this.f36472d++;
    }

    public final void g() {
        if (((AbstractList) this.f36474f).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        g();
        int i12 = this.f36472d;
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", i12, ", size: "));
        }
        return this.f36470b[this.f36471c + i11];
    }

    public final void h() {
        if (this.f36474f.f36478d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        g();
        Object[] objArr = this.f36470b;
        int i11 = this.f36472d;
        int iHashCode = 1;
        for (int i12 = 0; i12 < i11; i12++) {
            Object obj = objArr[this.f36471c + i12];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        g();
        for (int i11 = 0; i11 < this.f36472d; i11++) {
            if (Intrinsics.areEqual(this.f36470b[this.f36471c + i11], obj)) {
                return i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        g();
        return this.f36472d == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final Object k(int i11) {
        Object objK;
        ((AbstractList) this).modCount++;
        b bVar = this.f36473e;
        if (bVar != null) {
            objK = bVar.k(i11);
        } else {
            c cVar = c.f36475e;
            objK = this.f36474f.k(i11);
        }
        this.f36472d--;
        return objK;
    }

    public final void l(int i11, int i12) {
        if (i12 > 0) {
            ((AbstractList) this).modCount++;
        }
        b bVar = this.f36473e;
        if (bVar != null) {
            bVar.l(i11, i12);
        } else {
            c cVar = c.f36475e;
            this.f36474f.l(i11, i12);
        }
        this.f36472d -= i12;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        g();
        for (int i11 = this.f36472d - 1; i11 >= 0; i11--) {
            if (Intrinsics.areEqual(this.f36470b[this.f36471c + i11], obj)) {
                return i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final int m(int i11, int i12, Collection collection, boolean z5) {
        int iM;
        b bVar = this.f36473e;
        if (bVar != null) {
            iM = bVar.m(i11, i12, collection, z5);
        } else {
            c cVar = c.f36475e;
            iM = this.f36474f.m(i11, i12, collection, z5);
        }
        if (iM > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f36472d -= iM;
        return iM;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        h();
        g();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            b(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        h();
        g();
        return m(this.f36471c, this.f36472d, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        h();
        g();
        return m(this.f36471c, this.f36472d, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        h();
        g();
        int i12 = this.f36472d;
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", i12, ", size: "));
        }
        Object[] objArr = this.f36470b;
        int i13 = this.f36471c;
        Object obj2 = objArr[i13 + i11];
        objArr[i13 + i11] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i11, int i12) {
        ee.b(i11, i12, this.f36472d);
        return new b(this.f36470b, this.f36471c + i11, i12 - i11, this, this.f36474f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        g();
        int length = array.length;
        int i11 = this.f36472d;
        int i12 = this.f36471c;
        if (length < i11) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f36470b, i12, i11 + i12, array.getClass());
            Intrinsics.checkNotNullExpressionValue(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        fe.d(0, i12, i11 + i12, this.f36470b, array);
        ge.d(array, this.f36472d);
        return array;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        g();
        return of.a(this.f36470b, this.f36471c, this.f36472d, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i11) {
        g();
        int i12 = this.f36472d;
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", i12, ", size: "));
        }
        return new a(this, i11);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        h();
        g();
        int i12 = this.f36472d;
        if (i11 >= 0 && i11 <= i12) {
            f(this.f36471c + i11, obj);
            return;
        }
        throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", i12, ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i11, Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        h();
        g();
        int i12 = this.f36472d;
        if (i11 >= 0 && i11 <= i12) {
            int size = elements.size();
            e(this.f36471c + i11, elements, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", i12, ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        g();
        Object[] objArr = this.f36470b;
        int i11 = this.f36472d;
        int i12 = this.f36471c;
        return fe.h(i12, i11 + i12, objArr);
    }
}
