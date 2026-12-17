package uc;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d1 extends f1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f41161d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object f41162e;

    public d1(Object obj) {
        obj.getClass();
        this.f41162e = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.f1
    public f1 E() {
        switch (this.f41161d) {
            case 0:
                return (f1) this.f41162e;
            default:
                return super.E();
        }
    }

    @Override // uc.f1
    /* JADX INFO: renamed from: G */
    public final f1 subList(int i11, int i12) {
        switch (this.f41161d) {
            case 0:
                f1 f1Var = (f1) this.f41162e;
                tc.b.m(i11, i12, f1Var.size());
                return f1Var.subList(f1Var.size() - i12, f1Var.size() - i11).E();
            default:
                tc.b.m(i11, i12, 1);
                return i11 == i12 ? w3.f41348e : this;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.f1, uc.x0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f41161d) {
            case 0:
                return ((f1) this.f41162e).contains(obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // uc.x0
    public final boolean f() {
        switch (this.f41161d) {
            case 0:
                return ((f1) this.f41162e).f();
            default:
                return false;
        }
    }

    @Override // uc.f1, uc.x0
    /* JADX INFO: renamed from: g */
    public e5 iterator() {
        switch (this.f41161d) {
            case 1:
                return new t2(this.f41162e);
            default:
                return super.iterator();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.List
    public final Object get(int i11) {
        switch (this.f41161d) {
            case 0:
                f1 f1Var = (f1) this.f41162e;
                tc.b.h(i11, f1Var.size());
                return f1Var.get((f1Var.size() - 1) - i11);
            default:
                tc.b.h(i11, 1);
                return this.f41162e;
        }
    }

    @Override // uc.f1, java.util.List
    public int indexOf(Object obj) {
        switch (this.f41161d) {
            case 0:
                f1 f1Var = (f1) this.f41162e;
                int iLastIndexOf = f1Var.lastIndexOf(obj);
                if (iLastIndexOf >= 0) {
                    return (f1Var.size() - 1) - iLastIndexOf;
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // uc.x0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public final Iterator iterator() {
        switch (this.f41161d) {
            case 0:
                return listIterator(0);
            default:
                return iterator();
        }
    }

    @Override // uc.f1, java.util.List
    public int lastIndexOf(Object obj) {
        switch (this.f41161d) {
            case 0:
                f1 f1Var = (f1) this.f41162e;
                int iIndexOf = f1Var.indexOf(obj);
                if (iIndexOf >= 0) {
                    return (f1Var.size() - 1) - iIndexOf;
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // uc.f1, java.util.List
    public ListIterator listIterator() {
        switch (this.f41161d) {
            case 0:
                return listIterator(0);
            default:
                return super.listIterator();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        switch (this.f41161d) {
            case 0:
                return ((f1) this.f41162e).size();
            default:
                return 1;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.f1, uc.x0, java.util.Collection, java.lang.Iterable, java.util.Set
    public Spliterator spliterator() {
        switch (this.f41161d) {
            case 1:
                return Collections.singleton(this.f41162e).spliterator();
            default:
                return super.spliterator();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.f1, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i11, int i12) {
        switch (this.f41161d) {
            case 0:
                break;
        }
        return subList(i11, i12);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        switch (this.f41161d) {
            case 1:
                return "[" + this.f41162e.toString() + ']';
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.f1, java.util.List
    public /* bridge */ /* synthetic */ ListIterator listIterator(int i11) {
        switch (this.f41161d) {
            case 0:
                return listIterator(i11);
            default:
                return super.listIterator(i11);
        }
    }

    public d1(f1 f1Var) {
        this.f41162e = f1Var;
    }
}
