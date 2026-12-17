package ia;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends n implements ListIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f23240d;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public f(h hVar, int i11) {
        int size = hVar.size();
        if (i11 < 0 || i11 > size) {
            throw new IndexOutOfBoundsException(a.f(i11, size, "index"));
        }
        this.f23238b = size;
        this.f23239c = i11;
        this.f23240d = hVar;
    }

    public final Object a(int i11) {
        return this.f23240d.get(i11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f23239c < this.f23238b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f23239c > 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f23239c;
        this.f23239c = i11 + 1;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f23239c;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f23239c - 1;
        this.f23239c = i11;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f23239c - 1;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
