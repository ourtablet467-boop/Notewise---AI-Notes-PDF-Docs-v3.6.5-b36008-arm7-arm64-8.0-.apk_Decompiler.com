package pa;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m extends ha.g implements ListIterator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f34821e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public m(o oVar, int i11) {
        super(5);
        int size = oVar.size();
        if (i11 < 0 || i11 > size) {
            throw new IndexOutOfBoundsException(na.ve.c(i11, size, "index"));
        }
        this.f34819c = size;
        this.f34820d = i11;
        this.f34821e = oVar;
    }

    public final Object a(int i11) {
        return this.f34821e.get(i11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f34820d < this.f34819c;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f34820d > 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f34820d;
        this.f34820d = i11 + 1;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f34820d;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f34820d - 1;
        this.f34820d = i11;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f34820d - 1;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
