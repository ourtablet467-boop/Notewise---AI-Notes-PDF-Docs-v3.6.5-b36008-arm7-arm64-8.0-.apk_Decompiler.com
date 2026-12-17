package w;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Collection {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f43684b;

    public d(e eVar) {
        this.f43684b = eVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f43684b.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f43684b.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f43684b.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new a(this.f43684b, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        e eVar = this.f43684b;
        int iA = eVar.a(obj);
        if (iA < 0) {
            return false;
        }
        eVar.i(iA);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        e eVar = this.f43684b;
        int i11 = eVar.f43706d;
        int i12 = 0;
        boolean z5 = false;
        while (i12 < i11) {
            if (collection.contains(eVar.k(i12))) {
                eVar.i(i12);
                i12--;
                i11--;
                z5 = true;
            }
            i12++;
        }
        return z5;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        e eVar = this.f43684b;
        int i11 = eVar.f43706d;
        int i12 = 0;
        boolean z5 = false;
        while (i12 < i11) {
            if (!collection.contains(eVar.k(i12))) {
                eVar.i(i12);
                i12--;
                i11--;
                z5 = true;
            }
            i12++;
        }
        return z5;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f43684b.f43706d;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        e eVar = this.f43684b;
        int i11 = eVar.f43706d;
        Object[] objArr = new Object[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = eVar.k(i12);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        e eVar = this.f43684b;
        int i11 = eVar.f43706d;
        if (objArr.length < i11) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i11);
        }
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = eVar.k(i12);
        }
        if (objArr.length > i11) {
            objArr[i11] = null;
        }
        return objArr;
    }
}
