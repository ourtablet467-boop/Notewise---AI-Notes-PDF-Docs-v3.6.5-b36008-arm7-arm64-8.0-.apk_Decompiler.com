package q40;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import jr.DA.SBbC;
import kotlin.jvm.internal.Intrinsics;
import na.ee;
import na.fe;
import na.ge;
import na.of;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends p40.e implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f36475e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f36476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36478d;

    static {
        c cVar = new c(0);
        cVar.f36478d = true;
        f36475e = cVar;
    }

    public c(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.f36476b = new Object[i11];
    }

    @Override // p40.e
    public final int a() {
        return this.f36477c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        g();
        int i11 = this.f36477c;
        ((AbstractList) this).modCount++;
        h(i11, 1);
        this.f36476b[i11] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        g();
        int size = elements.size();
        e(this.f36477c, elements, size);
        return size > 0;
    }

    @Override // p40.e
    public final Object b(int i11) {
        g();
        int i12 = this.f36477c;
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", i12, ", size: "));
        }
        return k(i11);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        g();
        l(0, this.f36477c);
    }

    public final void e(int i11, Collection collection, int i12) {
        ((AbstractList) this).modCount++;
        h(i11, i12);
        Iterator it = collection.iterator();
        for (int i13 = 0; i13 < i12; i13++) {
            this.f36476b[i11 + i13] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f36476b;
            int i11 = this.f36477c;
            if (i11 == list.size()) {
                for (int i12 = 0; i12 < i11; i12++) {
                    if (Intrinsics.areEqual(objArr[i12], list.get(i12))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(int i11, Object obj) {
        ((AbstractList) this).modCount++;
        h(i11, 1);
        this.f36476b[i11] = obj;
    }

    public final void g() {
        if (this.f36478d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        int i12 = this.f36477c;
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", i12, ", size: "));
        }
        return this.f36476b[i11];
    }

    public final void h(int i11, int i12) {
        int i13 = this.f36477c + i12;
        if (i13 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f36476b;
        if (i13 > objArr.length) {
            int length = objArr.length;
            int i14 = length + (length >> 1);
            if (i14 - i13 < 0) {
                i14 = i13;
            }
            if (i14 - 2147483639 > 0) {
                i14 = i13 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i14);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.f36476b = objArrCopyOf;
        }
        Object[] objArr2 = this.f36476b;
        fe.d(i11 + i12, i11, this.f36477c, objArr2, objArr2);
        this.f36477c += i12;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f36476b;
        int i11 = this.f36477c;
        int iHashCode = 1;
        for (int i12 = 0; i12 < i11; i12++) {
            Object obj = objArr[i12];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i11 = 0; i11 < this.f36477c; i11++) {
            if (Intrinsics.areEqual(this.f36476b[i11], obj)) {
                return i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f36477c == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final Object k(int i11) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f36476b;
        Object obj = objArr[i11];
        fe.d(i11, i11 + 1, this.f36477c, objArr, objArr);
        Object[] objArr2 = this.f36476b;
        int i12 = this.f36477c - 1;
        Intrinsics.checkNotNullParameter(objArr2, "<this>");
        objArr2[i12] = null;
        this.f36477c--;
        return obj;
    }

    public final void l(int i11, int i12) {
        if (i12 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f36476b;
        fe.d(i11, i11 + i12, this.f36477c, objArr, objArr);
        Object[] objArr2 = this.f36476b;
        int i13 = this.f36477c;
        of.b(i13 - i12, i13, objArr2);
        this.f36477c -= i12;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i11 = this.f36477c - 1; i11 >= 0; i11--) {
            if (Intrinsics.areEqual(this.f36476b[i11], obj)) {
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
        int i13 = 0;
        int i14 = 0;
        while (i13 < i12) {
            int i15 = i11 + i13;
            if (collection.contains(this.f36476b[i15]) == z5) {
                Object[] objArr = this.f36476b;
                i13++;
                objArr[i14 + i11] = objArr[i15];
                i14++;
            } else {
                i13++;
            }
        }
        int i16 = i12 - i14;
        Object[] objArr2 = this.f36476b;
        fe.d(i11 + i14, i12 + i11, this.f36477c, objArr2, objArr2);
        Object[] objArr3 = this.f36476b;
        int i17 = this.f36477c;
        of.b(i17 - i16, i17, objArr3);
        if (i16 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f36477c -= i16;
        return i16;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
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
        g();
        return m(0, this.f36477c, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        g();
        return m(0, this.f36477c, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        g();
        int i12 = this.f36477c;
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", i12, ", size: "));
        }
        Object[] objArr = this.f36476b;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i11, int i12) {
        ee.b(i11, i12, this.f36477c);
        return new b(this.f36476b, i11, i12 - i11, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, SBbC.PlMipbYT);
        int length = objArr.length;
        int i11 = this.f36477c;
        if (length < i11) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f36476b, 0, i11, objArr.getClass());
            Intrinsics.checkNotNullExpressionValue(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        fe.d(0, 0, i11, this.f36476b, objArr);
        ge.d(objArr, this.f36477c);
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return of.a(this.f36476b, 0, this.f36477c, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i11) {
        int i12 = this.f36477c;
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", i12, ", size: "));
        }
        return new a(this, i11);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i11, Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        g();
        int i12 = this.f36477c;
        if (i11 >= 0 && i11 <= i12) {
            int size = elements.size();
            e(i11, elements, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", i12, ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return fe.h(0, this.f36477c, this.f36476b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        g();
        int i12 = this.f36477c;
        if (i11 >= 0 && i11 <= i12) {
            ((AbstractList) this).modCount++;
            h(i11, 1);
            this.f36476b[i11] = obj;
            return;
        }
        throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", i12, ", size: "));
    }
}
