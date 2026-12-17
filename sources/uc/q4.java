package uc;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q4 extends x4 {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.s4, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        boolean zContains;
        synchronized (this.f41344c) {
            zContains = !(obj instanceof Map.Entry) ? false : b().contains(new f3((Map.Entry) obj));
        }
        return zContains;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.s4, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        boolean z5;
        synchronized (this.f41344c) {
            Set setB = b();
            Iterator it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z5 = true;
                    break;
                }
                if (!setB.contains(it.next())) {
                    z5 = false;
                    break;
                }
            }
        }
        return z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.x4, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        boolean zN;
        if (obj == this) {
            return true;
        }
        synchronized (this.f41344c) {
            zN = c0.n(b(), obj);
        }
        return zN;
    }

    @Override // uc.s4, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new e3(this, super.iterator(), 1);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.s4, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        boolean zRemove;
        synchronized (this.f41344c) {
            zRemove = !(obj instanceof Map.Entry) ? false : b().remove(new f3((Map.Entry) obj));
        }
        return zRemove;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.s4, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        boolean z5;
        synchronized (this.f41344c) {
            Iterator it = b().iterator();
            collection.getClass();
            z5 = false;
            while (true) {
                while (true) {
                    if (it.hasNext()) {
                        if (collection.contains(it.next())) {
                            it.remove();
                            z5 = true;
                        }
                    }
                }
            }
        }
        return z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.s4, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        boolean z5;
        synchronized (this.f41344c) {
            Iterator it = b().iterator();
            collection.getClass();
            z5 = false;
            while (true) {
                while (true) {
                    if (it.hasNext()) {
                        if (!collection.contains(it.next())) {
                            it.remove();
                            z5 = true;
                        }
                    }
                }
            }
        }
        return z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.s4, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        Object[] objArr;
        synchronized (this.f41344c) {
            Set setB = b();
            objArr = new Object[setB.size()];
            Iterator it = setB.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                objArr[i11] = it.next();
                i11++;
            }
        }
        return objArr;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.s4, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        synchronized (this.f41344c) {
            Set setB = b();
            int size = setB.size();
            int i11 = 0;
            if (objArr.length < size) {
                if (objArr.length != 0) {
                    objArr = Arrays.copyOf(objArr, 0);
                }
                objArr = Arrays.copyOf(objArr, size);
            }
            Iterator it = setB.iterator();
            while (it.hasNext()) {
                objArr[i11] = it.next();
                i11++;
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
        }
        return objArr;
    }
}
