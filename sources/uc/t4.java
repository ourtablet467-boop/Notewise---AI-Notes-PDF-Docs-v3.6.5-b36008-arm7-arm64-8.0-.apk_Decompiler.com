package uc;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class t4 extends s4 implements List {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.List
    public final void add(int i11, Object obj) {
        synchronized (this.f41344c) {
            b().add(i11, obj);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.List
    public final boolean addAll(int i11, Collection collection) {
        boolean zAddAll;
        synchronized (this.f41344c) {
            zAddAll = b().addAll(i11, collection);
        }
        return zAddAll;
    }

    @Override // uc.s4
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final List b() {
        return (List) ((Collection) this.f41343b);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (obj == this) {
            return true;
        }
        synchronized (this.f41344c) {
            zEquals = b().equals(obj);
        }
        return zEquals;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.List
    public final Object get(int i11) {
        Object obj;
        synchronized (this.f41344c) {
            obj = b().get(i11);
        }
        return obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int iHashCode;
        synchronized (this.f41344c) {
            iHashCode = b().hashCode();
        }
        return iHashCode;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.List
    public final int indexOf(Object obj) {
        int iIndexOf;
        synchronized (this.f41344c) {
            iIndexOf = b().indexOf(obj);
        }
        return iIndexOf;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int iLastIndexOf;
        synchronized (this.f41344c) {
            iLastIndexOf = b().lastIndexOf(obj);
        }
        return iLastIndexOf;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return b().listIterator();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.List
    public final Object remove(int i11) {
        Object objRemove;
        synchronized (this.f41344c) {
            objRemove = b().remove(i11);
        }
        return objRemove;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        synchronized (this.f41344c) {
            b().replaceAll(unaryOperator);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.List
    public final Object set(int i11, Object obj) {
        Object obj2;
        synchronized (this.f41344c) {
            obj2 = b().set(i11, obj);
        }
        return obj2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.List
    public final void sort(Comparator comparator) {
        synchronized (this.f41344c) {
            b().sort(comparator);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.List
    public final List subList(int i11, int i12) {
        t4 t4VarA;
        synchronized (this.f41344c) {
            t4VarA = c0.A(b().subList(i11, i12), this.f41344c);
        }
        return t4VarA;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i11) {
        return b().listIterator(i11);
    }
}
