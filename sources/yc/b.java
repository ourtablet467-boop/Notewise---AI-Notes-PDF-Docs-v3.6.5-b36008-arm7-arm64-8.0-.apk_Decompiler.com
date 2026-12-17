package yc;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractList implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f46191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f46193d;

    public b(int[] iArr, int i11, int i12) {
        this.f46191b = iArr;
        this.f46192c = i11;
        this.f46193d = i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i11 = this.f46192c;
            while (true) {
                if (i11 >= this.f46193d) {
                    i11 = -1;
                    break;
                }
                if (this.f46191b[i11] == iIntValue) {
                    break;
                }
                i11++;
            }
            if (i11 != -1) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return super.equals(obj);
        }
        b bVar = (b) obj;
        int size = size();
        if (bVar.size() != size) {
            return false;
        }
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f46191b[this.f46192c + i11] != bVar.f46191b[bVar.f46192c + i11]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        tc.b.h(i11, size());
        return Integer.valueOf(this.f46191b[this.f46192c + i11]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i11 = 1;
        for (int i12 = this.f46192c; i12 < this.f46193d; i12++) {
            i11 = (i11 * 31) + this.f46191b[i12];
        }
        return i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i11 = this.f46192c;
            int i12 = i11;
            while (true) {
                if (i12 >= this.f46193d) {
                    i12 = -1;
                    break;
                }
                if (this.f46191b[i12] == iIntValue) {
                    break;
                }
                i12++;
            }
            if (i12 >= 0) {
                return i12 - i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i11;
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i12 = this.f46193d - 1;
            while (true) {
                i11 = this.f46192c;
                if (i12 < i11) {
                    i12 = -1;
                    break;
                }
                if (this.f46191b[i12] == iIntValue) {
                    break;
                }
                i12--;
            }
            if (i12 >= 0) {
                return i12 - i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        Integer num = (Integer) obj;
        tc.b.h(i11, size());
        int i12 = this.f46192c + i11;
        int[] iArr = this.f46191b;
        int i13 = iArr[i12];
        num.getClass();
        iArr[i12] = num.intValue();
        return Integer.valueOf(i13);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46193d - this.f46192c;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public final Spliterator spliterator() {
        return Spliterators.spliterator(this.f46191b, this.f46192c, this.f46193d, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i11, int i12) {
        tc.b.m(i11, i12, size());
        if (i11 == i12) {
            return Collections.EMPTY_LIST;
        }
        int i13 = this.f46192c;
        return new b(this.f46191b, i11 + i13, i13 + i12);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(size() * 5);
        sb2.append('[');
        int[] iArr = this.f46191b;
        int i11 = this.f46192c;
        sb2.append(iArr[i11]);
        while (true) {
            i11++;
            if (i11 >= this.f46193d) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(iArr[i11]);
        }
    }
}
