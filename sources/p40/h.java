package p40;

import com.onesignal.common.threading.sag.isCTHrQmz;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import na.ee;
import na.fe;
import na.ge;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object[] f34272e = new Object[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f34274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34275d;

    public h() {
        this.f34274c = f34272e;
    }

    @Override // p40.e
    public final int a() {
        return this.f34275d;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        int length;
        int i12 = this.f34275d;
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", i12, ", size: "));
        }
        if (i11 == i12) {
            addLast(obj);
            return;
        }
        if (i11 == 0) {
            addFirst(obj);
            return;
        }
        m();
        e(this.f34275d + 1);
        int iL = l(this.f34273b + i11);
        int i13 = this.f34275d;
        if (i11 < ((i13 + 1) >> 1)) {
            if (iL == 0) {
                Object[] objArr = this.f34274c;
                Intrinsics.checkNotNullParameter(objArr, "<this>");
                iL = objArr.length;
            }
            int i14 = iL - 1;
            int i15 = this.f34273b;
            if (i15 == 0) {
                Object[] objArr2 = this.f34274c;
                Intrinsics.checkNotNullParameter(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i15 - 1;
            }
            int i16 = this.f34273b;
            if (i14 >= i16) {
                Object[] objArr3 = this.f34274c;
                objArr3[length] = objArr3[i16];
                fe.d(i16, i16 + 1, i14 + 1, objArr3, objArr3);
            } else {
                Object[] objArr4 = this.f34274c;
                fe.d(i16 - 1, i16, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.f34274c;
                objArr5[objArr5.length - 1] = objArr5[0];
                fe.d(0, 1, i14 + 1, objArr5, objArr5);
            }
            this.f34274c[i14] = obj;
            this.f34273b = length;
        } else {
            int iL2 = l(i13 + this.f34273b);
            if (iL < iL2) {
                Object[] objArr6 = this.f34274c;
                fe.d(iL + 1, iL, iL2, objArr6, objArr6);
            } else {
                Object[] objArr7 = this.f34274c;
                fe.d(1, 0, iL2, objArr7, objArr7);
                Object[] objArr8 = this.f34274c;
                objArr8[0] = objArr8[objArr8.length - 1];
                fe.d(iL + 1, iL, objArr8.length - 1, objArr8, objArr8);
            }
            this.f34274c[iL] = obj;
        }
        this.f34275d++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i11, Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int i12 = this.f34275d;
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", i12, ", size: "));
        }
        if (elements.isEmpty()) {
            return false;
        }
        if (i11 == this.f34275d) {
            return addAll(elements);
        }
        m();
        e(elements.size() + this.f34275d);
        int iL = l(this.f34275d + this.f34273b);
        int iL2 = l(this.f34273b + i11);
        int size = elements.size();
        if (i11 >= ((this.f34275d + 1) >> 1)) {
            int i13 = iL2 + size;
            if (iL2 < iL) {
                int i14 = size + iL;
                Object[] objArr = this.f34274c;
                if (i14 <= objArr.length) {
                    fe.d(i13, iL2, iL, objArr, objArr);
                } else if (i13 >= objArr.length) {
                    fe.d(i13 - objArr.length, iL2, iL, objArr, objArr);
                } else {
                    int length = iL - (i14 - objArr.length);
                    fe.d(0, length, iL, objArr, objArr);
                    Object[] objArr2 = this.f34274c;
                    fe.d(i13, iL2, length, objArr2, objArr2);
                }
            } else {
                Object[] objArr3 = this.f34274c;
                fe.d(size, 0, iL, objArr3, objArr3);
                Object[] objArr4 = this.f34274c;
                if (i13 >= objArr4.length) {
                    fe.d(i13 - objArr4.length, iL2, objArr4.length, objArr4, objArr4);
                } else {
                    fe.d(0, objArr4.length - size, objArr4.length, objArr4, objArr4);
                    Object[] objArr5 = this.f34274c;
                    fe.d(i13, iL2, objArr5.length - size, objArr5, objArr5);
                }
            }
            d(iL2, elements);
            return true;
        }
        int i15 = this.f34273b;
        int length2 = i15 - size;
        if (iL2 < i15) {
            Object[] objArr6 = this.f34274c;
            fe.d(length2, i15, objArr6.length, objArr6, objArr6);
            if (size >= iL2) {
                Object[] objArr7 = this.f34274c;
                fe.d(objArr7.length - size, 0, iL2, objArr7, objArr7);
            } else {
                Object[] objArr8 = this.f34274c;
                fe.d(objArr8.length - size, 0, size, objArr8, objArr8);
                Object[] objArr9 = this.f34274c;
                fe.d(0, size, iL2, objArr9, objArr9);
            }
        } else if (length2 >= 0) {
            Object[] objArr10 = this.f34274c;
            fe.d(length2, i15, iL2, objArr10, objArr10);
        } else {
            Object[] objArr11 = this.f34274c;
            length2 += objArr11.length;
            int i16 = iL2 - i15;
            int length3 = objArr11.length - length2;
            if (length3 >= i16) {
                fe.d(length2, i15, iL2, objArr11, objArr11);
            } else {
                fe.d(length2, i15, i15 + length3, objArr11, objArr11);
                Object[] objArr12 = this.f34274c;
                fe.d(0, this.f34273b + length3, iL2, objArr12, objArr12);
            }
        }
        this.f34273b = length2;
        d(h(iL2 - size), elements);
        return true;
    }

    public final void addFirst(Object obj) {
        m();
        e(this.f34275d + 1);
        int length = this.f34273b;
        if (length == 0) {
            Object[] objArr = this.f34274c;
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            length = objArr.length;
        }
        int i11 = length - 1;
        this.f34273b = i11;
        this.f34274c[i11] = obj;
        this.f34275d++;
    }

    public final void addLast(Object obj) {
        m();
        e(a() + 1);
        this.f34274c[l(a() + this.f34273b)] = obj;
        this.f34275d = a() + 1;
    }

    @Override // p40.e
    public final Object b(int i11) {
        int i12 = this.f34275d;
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", i12, ", size: "));
        }
        if (i11 == m.f(this)) {
            return removeLast();
        }
        if (i11 == 0) {
            return removeFirst();
        }
        m();
        int iL = l(this.f34273b + i11);
        Object[] objArr = this.f34274c;
        Object obj = objArr[iL];
        if (i11 < (this.f34275d >> 1)) {
            int i13 = this.f34273b;
            if (iL >= i13) {
                fe.d(i13 + 1, i13, iL, objArr, objArr);
            } else {
                fe.d(1, 0, iL, objArr, objArr);
                Object[] objArr2 = this.f34274c;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i14 = this.f34273b;
                fe.d(i14 + 1, i14, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f34274c;
            int i15 = this.f34273b;
            objArr3[i15] = null;
            this.f34273b = f(i15);
        } else {
            int iL2 = l(m.f(this) + this.f34273b);
            if (iL <= iL2) {
                Object[] objArr4 = this.f34274c;
                fe.d(iL, iL + 1, iL2 + 1, objArr4, objArr4);
            } else {
                Object[] objArr5 = this.f34274c;
                fe.d(iL, iL + 1, objArr5.length, objArr5, objArr5);
                Object[] objArr6 = this.f34274c;
                objArr6[objArr6.length - 1] = objArr6[0];
                fe.d(0, 1, iL2 + 1, objArr6, objArr6);
            }
            this.f34274c[iL2] = null;
        }
        this.f34275d--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            m();
            k(this.f34273b, l(a() + this.f34273b));
        }
        this.f34273b = 0;
        this.f34275d = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i11, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f34274c.length;
        while (i11 < length && it.hasNext()) {
            this.f34274c[i11] = it.next();
            i11++;
        }
        int i12 = this.f34273b;
        for (int i13 = 0; i13 < i12 && it.hasNext(); i13++) {
            this.f34274c[i13] = it.next();
        }
        this.f34275d = collection.size() + this.f34275d;
    }

    public final void e(int i11) {
        if (i11 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f34274c;
        if (i11 <= objArr.length) {
            return;
        }
        if (objArr == f34272e) {
            if (i11 < 10) {
                i11 = 10;
            }
            this.f34274c = new Object[i11];
            return;
        }
        int length = objArr.length;
        int i12 = length + (length >> 1);
        if (i12 - i11 < 0) {
            i12 = i11;
        }
        if (i12 - 2147483639 > 0) {
            i12 = i11 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i12];
        fe.d(0, this.f34273b, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.f34274c;
        int length2 = objArr3.length;
        int i13 = this.f34273b;
        fe.d(length2 - i13, 0, i13, objArr3, objArr2);
        this.f34273b = 0;
        this.f34274c = objArr2;
    }

    public final int f(int i11) {
        Object[] objArr = this.f34274c;
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        if (i11 == objArr.length - 1) {
            return 0;
        }
        return i11 + 1;
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f34274c[this.f34273b];
    }

    public final Object g() {
        if (isEmpty()) {
            return null;
        }
        return this.f34274c[l(m.f(this) + this.f34273b)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        int iA = a();
        if (i11 < 0 || i11 >= iA) {
            throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", iA, ", size: "));
        }
        return this.f34274c[l(this.f34273b + i11)];
    }

    public final int h(int i11) {
        return i11 < 0 ? i11 + this.f34274c.length : i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i11;
        int iL = l(a() + this.f34273b);
        int length = this.f34273b;
        if (length < iL) {
            while (length < iL) {
                if (Intrinsics.areEqual(obj, this.f34274c[length])) {
                    i11 = this.f34273b;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.f34273b) < iL) {
            return -1;
        }
        int length2 = this.f34274c.length;
        while (true) {
            if (length >= length2) {
                for (int i12 = 0; i12 < iL; i12++) {
                    if (Intrinsics.areEqual(obj, this.f34274c[i12])) {
                        length = i12 + this.f34274c.length;
                        i11 = this.f34273b;
                        break;
                    }
                }
                return -1;
            }
            if (Intrinsics.areEqual(obj, this.f34274c[length])) {
                i11 = this.f34273b;
                break;
            }
            length++;
        }
        return length - i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return a() == 0;
    }

    public final void k(int i11, int i12) {
        if (i11 < i12) {
            fe.j(this.f34274c, null, i11, i12);
            return;
        }
        Object[] objArr = this.f34274c;
        fe.j(objArr, null, i11, objArr.length);
        fe.j(this.f34274c, null, 0, i12);
    }

    public final int l(int i11) {
        Object[] objArr = this.f34274c;
        return i11 >= objArr.length ? i11 - objArr.length : i11;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f34274c[l(m.f(this) + this.f34273b)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i11;
        int iL = l(this.f34275d + this.f34273b);
        int i12 = this.f34273b;
        if (i12 < iL) {
            length = iL - 1;
            if (i12 <= length) {
                while (!Intrinsics.areEqual(obj, this.f34274c[length])) {
                    if (length != i12) {
                        length--;
                    }
                }
                i11 = this.f34273b;
                return length - i11;
            }
            return -1;
        }
        if (!isEmpty() && this.f34273b >= iL) {
            for (int i13 = iL - 1; -1 < i13; i13--) {
                if (Intrinsics.areEqual(obj, this.f34274c[i13])) {
                    length = i13 + this.f34274c.length;
                    i11 = this.f34273b;
                    return length - i11;
                }
            }
            Object[] objArr = this.f34274c;
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            length = objArr.length - 1;
            int i14 = this.f34273b;
            if (i14 <= length) {
                while (!Intrinsics.areEqual(obj, this.f34274c[length])) {
                    if (length != i14) {
                        length--;
                    }
                }
                i11 = this.f34273b;
                return length - i11;
            }
        }
        return -1;
    }

    public final void m() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        b(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        int iL;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z5 = false;
        z5 = false;
        z5 = false;
        if (!isEmpty() && this.f34274c.length != 0) {
            int iL2 = l(a() + this.f34273b);
            int i11 = this.f34273b;
            if (i11 < iL2) {
                iL = i11;
                while (i11 < iL2) {
                    Object obj = this.f34274c[i11];
                    if (elements.contains(obj)) {
                        z5 = true;
                    } else {
                        this.f34274c[iL] = obj;
                        iL++;
                    }
                    i11++;
                }
                fe.j(this.f34274c, null, iL, iL2);
            } else {
                int length = this.f34274c.length;
                boolean z11 = false;
                int i12 = i11;
                while (i11 < length) {
                    Object[] objArr = this.f34274c;
                    Object obj2 = objArr[i11];
                    objArr[i11] = null;
                    if (elements.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.f34274c[i12] = obj2;
                        i12++;
                    }
                    i11++;
                }
                iL = l(i12);
                for (int i13 = 0; i13 < iL2; i13++) {
                    Object[] objArr2 = this.f34274c;
                    Object obj3 = objArr2[i13];
                    objArr2[i13] = null;
                    if (elements.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.f34274c[iL] = obj3;
                        iL = f(iL);
                    }
                }
                z5 = z11;
            }
            if (z5) {
                m();
                this.f34275d = h(iL - this.f34273b);
            }
        }
        return z5;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m();
        Object[] objArr = this.f34274c;
        int i11 = this.f34273b;
        Object obj = objArr[i11];
        objArr[i11] = null;
        this.f34273b = f(i11);
        this.f34275d = a() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m();
        int iL = l(m.f(this) + this.f34273b);
        Object[] objArr = this.f34274c;
        Object obj = objArr[iL];
        objArr[iL] = null;
        this.f34275d = a() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i11, int i12) {
        ee.b(i11, i12, this.f34275d);
        int i13 = i12 - i11;
        if (i13 == 0) {
            return;
        }
        if (i13 == this.f34275d) {
            clear();
            return;
        }
        if (i13 == 1) {
            b(i11);
            return;
        }
        m();
        if (i11 < this.f34275d - i12) {
            int iL = l(this.f34273b + (i11 - 1));
            int iL2 = l(this.f34273b + (i12 - 1));
            while (i11 > 0) {
                int i14 = iL + 1;
                int iMin = Math.min(i11, Math.min(i14, iL2 + 1));
                Object[] objArr = this.f34274c;
                int i15 = iL2 - iMin;
                int i16 = iL - iMin;
                fe.d(i15 + 1, i16 + 1, i14, objArr, objArr);
                iL = h(i16);
                iL2 = h(i15);
                i11 -= iMin;
            }
            int iL3 = l(this.f34273b + i13);
            k(this.f34273b, iL3);
            this.f34273b = iL3;
        } else {
            int iL4 = l(this.f34273b + i12);
            int iL5 = l(this.f34273b + i11);
            int i17 = this.f34275d;
            while (true) {
                i17 -= i12;
                if (i17 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f34274c;
                i12 = Math.min(i17, Math.min(objArr2.length - iL4, objArr2.length - iL5));
                Object[] objArr3 = this.f34274c;
                int i18 = iL4 + i12;
                fe.d(iL5, iL4, i18, objArr3, objArr3);
                iL4 = l(i18);
                iL5 = l(iL5 + i12);
            }
            int iL6 = l(this.f34275d + this.f34273b);
            k(h(iL6 - i13), iL6);
        }
        this.f34275d -= i13;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        int iL;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z5 = false;
        z5 = false;
        z5 = false;
        if (!isEmpty() && this.f34274c.length != 0) {
            int iL2 = l(a() + this.f34273b);
            int i11 = this.f34273b;
            if (i11 < iL2) {
                iL = i11;
                while (i11 < iL2) {
                    Object obj = this.f34274c[i11];
                    if (elements.contains(obj)) {
                        this.f34274c[iL] = obj;
                        iL++;
                    } else {
                        z5 = true;
                    }
                    i11++;
                }
                fe.j(this.f34274c, null, iL, iL2);
            } else {
                int length = this.f34274c.length;
                boolean z11 = false;
                int i12 = i11;
                while (i11 < length) {
                    Object[] objArr = this.f34274c;
                    Object obj2 = objArr[i11];
                    objArr[i11] = null;
                    if (elements.contains(obj2)) {
                        this.f34274c[i12] = obj2;
                        i12++;
                    } else {
                        z11 = true;
                    }
                    i11++;
                }
                iL = l(i12);
                for (int i13 = 0; i13 < iL2; i13++) {
                    Object[] objArr2 = this.f34274c;
                    Object obj3 = objArr2[i13];
                    objArr2[i13] = null;
                    if (elements.contains(obj3)) {
                        this.f34274c[iL] = obj3;
                        iL = f(iL);
                    } else {
                        z11 = true;
                    }
                }
                z5 = z11;
            }
            if (z5) {
                m();
                this.f34275d = h(iL - this.f34273b);
            }
        }
        return z5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        int iA = a();
        if (i11 < 0 || i11 >= iA) {
            throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", iA, ", size: "));
        }
        int iL = l(this.f34273b + i11);
        Object[] objArr = this.f34274c;
        Object obj2 = objArr[iL];
        objArr[iL] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    public h(int i11) {
        Object[] objArr;
        if (i11 == 0) {
            objArr = f34272e;
        } else if (i11 > 0) {
            objArr = new Object[i11];
        } else {
            throw new IllegalArgumentException(n2.q.g(i11, "Illegal Capacity: "));
        }
        this.f34274c = objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] reference) {
        Intrinsics.checkNotNullParameter(reference, "array");
        int length = reference.length;
        int i11 = this.f34275d;
        if (length < i11) {
            Intrinsics.checkNotNullParameter(reference, "reference");
            Object objNewInstance = Array.newInstance(reference.getClass().getComponentType(), i11);
            Intrinsics.checkNotNull(objNewInstance, isCTHrQmz.zUVHgX);
            reference = (Object[]) objNewInstance;
        }
        int iL = l(this.f34275d + this.f34273b);
        int i12 = this.f34273b;
        if (i12 < iL) {
            fe.f(i12, iL, 2, this.f34274c, reference);
        } else if (!isEmpty()) {
            Object[] objArr = this.f34274c;
            fe.d(0, this.f34273b, objArr.length, objArr, reference);
            Object[] objArr2 = this.f34274c;
            fe.d(objArr2.length - this.f34273b, 0, iL, objArr2, reference);
        }
        ge.d(reference, this.f34275d);
        return reference;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        m();
        e(elements.size() + a());
        d(l(a() + this.f34273b), elements);
        return true;
    }
}
