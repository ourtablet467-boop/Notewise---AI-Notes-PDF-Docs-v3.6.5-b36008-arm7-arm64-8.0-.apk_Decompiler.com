package uc;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a3 implements ListIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f41116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ListIterator f41117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f41118d;

    public a3(b3 b3Var, ListIterator listIterator) {
        this.f41117c = listIterator;
        this.f41118d = b3Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        ListIterator listIterator = this.f41117c;
        listIterator.add(obj);
        listIterator.previous();
        this.f41116b = false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f41117c.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f41117c.hasNext();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        ListIterator listIterator = this.f41117c;
        if (!listIterator.hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f41116b = true;
        return listIterator.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f41118d.a(this.f41117c.nextIndex());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final Object previous() {
        ListIterator listIterator = this.f41117c;
        if (!listIterator.hasNext()) {
            throw new NoSuchElementException();
        }
        this.f41116b = true;
        return listIterator.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return nextIndex() - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        tc.b.p("no calls to next() since the last call to remove()", this.f41116b);
        this.f41117c.remove();
        this.f41116b = false;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        tc.b.q(this.f41116b);
        this.f41117c.set(obj);
    }
}
