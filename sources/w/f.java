package w;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.jvm.internal.markers.KMutableSet;
import na.fe;
import p40.p;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Collection, Set, KMutableCollection, KMutableSet {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f43688b = x.a.f44771a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f43689c = x.a.f44773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f43690d;

    public f(int i11) {
        if (i11 > 0) {
            i.b(this, i11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0085  */
    /* JADX WARN: Code duplicated, block: B:28:0x008a  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Object a(int i11) {
        int i12 = this.f43690d;
        Object[] objArr = this.f43689c;
        Object obj = objArr[i11];
        if (i12 <= 1) {
            clear();
            return obj;
        }
        int i13 = i12 - 1;
        int[] iArr = this.f43688b;
        int i14 = 8;
        if (iArr.length > 8 && i12 < iArr.length / 3) {
            if (i12 > 8) {
                i14 = i12 + (i12 >> 1);
            }
            i.b(this, i14);
            if (i11 > 0) {
                fe.c(0, 0, i11, iArr, this.f43688b);
                fe.f(0, i11, 6, objArr, this.f43689c);
            }
            if (i11 < i13) {
                int i15 = i11 + 1;
                fe.c(i11, i15, i12, iArr, this.f43688b);
                fe.d(i11, i15, i12, objArr, this.f43689c);
            }
            if (i12 == this.f43690d) {
                throw new ConcurrentModificationException();
            }
            this.f43690d = i13;
            return obj;
        }
        if (i11 < i13) {
            int i16 = i11 + 1;
            fe.c(i11, i16, i12, iArr, iArr);
            Object[] objArr2 = this.f43689c;
            fe.d(i11, i16, i12, objArr2, objArr2);
        }
        this.f43689c[i13] = null;
        if (i12 == this.f43690d) {
            throw new ConcurrentModificationException();
        }
        this.f43690d = i13;
        return obj;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i11;
        int iC;
        int i12 = this.f43690d;
        if (obj == null) {
            Intrinsics.checkNotNullParameter(this, "<this>");
            iC = i.c(this, null, 0);
            i11 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i11 = iHashCode;
            iC = i.c(this, obj, iHashCode);
        }
        if (iC >= 0) {
            return false;
        }
        int i13 = ~iC;
        int[] iArr = this.f43688b;
        if (i12 >= iArr.length) {
            int i14 = 8;
            if (i12 >= 8) {
                i14 = (i12 >> 1) + i12;
            } else if (i12 < 4) {
                i14 = 4;
            }
            Object[] objArr = this.f43689c;
            i.b(this, i14);
            if (i12 != this.f43690d) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f43688b;
            if (iArr2.length != 0) {
                fe.c(0, 0, iArr.length, iArr, iArr2);
                fe.f(0, objArr.length, 6, objArr, this.f43689c);
            }
        }
        if (i13 < i12) {
            int[] iArr3 = this.f43688b;
            int i15 = i13 + 1;
            fe.c(i15, i13, i12, iArr3, iArr3);
            Object[] objArr2 = this.f43689c;
            fe.d(i15, i13, i12, objArr2, objArr2);
        }
        int i16 = this.f43690d;
        if (i12 == i16) {
            int[] iArr4 = this.f43688b;
            if (i13 < iArr4.length) {
                iArr4[i13] = i11;
                this.f43689c[i13] = obj;
                this.f43690d = i16 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        int size = elements.size() + this.f43690d;
        int i11 = this.f43690d;
        int[] iArr = this.f43688b;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f43689c;
            i.b(this, size);
            int i12 = this.f43690d;
            if (i12 > 0) {
                fe.c(0, 0, i12, iArr, this.f43688b);
                fe.f(0, this.f43690d, 6, objArr, this.f43689c);
            }
        }
        if (this.f43690d != i11) {
            throw new ConcurrentModificationException();
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f43690d != 0) {
            int[] iArr = x.a.f44771a;
            Intrinsics.checkNotNullParameter(iArr, "<set-?>");
            this.f43688b = iArr;
            Object[] objArr = x.a.f44773c;
            Intrinsics.checkNotNullParameter(objArr, "<set-?>");
            this.f43689c = objArr;
            this.f43690d = 0;
        }
        if (this.f43690d != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int iC;
        if (obj == null) {
            Intrinsics.checkNotNullParameter(this, "<this>");
            iC = i.c(this, null, 0);
        } else {
            iC = i.c(this, obj, obj.hashCode());
        }
        return iC >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            if (this.f43690d != ((Set) obj).size()) {
                return false;
            }
            try {
                int i11 = this.f43690d;
                for (int i12 = 0; i12 < i11; i12++) {
                    if (!((Set) obj).contains(this.f43689c[i12])) {
                        return false;
                    }
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f43688b;
        int i11 = this.f43690d;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 += iArr[i13];
        }
        return i12;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f43690d <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new a(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iC;
        if (obj == null) {
            Intrinsics.checkNotNullParameter(this, "<this>");
            iC = i.c(this, null, 0);
        } else {
            iC = i.c(this, obj, obj.hashCode());
        }
        if (iC < 0) {
            return false;
        }
        a(iC);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z5 = false;
        for (int i11 = this.f43690d - 1; -1 < i11; i11--) {
            if (!p.r(elements, this.f43689c[i11])) {
                a(i11);
                z5 = true;
            }
        }
        return z5;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f43690d;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return fe.h(0, this.f43690d, this.f43689c);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f43690d * 14);
        sb2.append('{');
        int i11 = this.f43690d;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            Object obj = this.f43689c[i12];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        int i11 = this.f43690d;
        if (array.length < i11) {
            array = (Object[]) Array.newInstance(array.getClass().getComponentType(), i11);
        } else if (array.length > i11) {
            array[i11] = null;
        }
        fe.d(0, 0, this.f43690d, this.f43689c, array);
        return array;
    }
}
