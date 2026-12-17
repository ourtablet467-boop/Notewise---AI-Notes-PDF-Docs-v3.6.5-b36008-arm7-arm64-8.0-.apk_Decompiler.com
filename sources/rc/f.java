package rc;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import na.hg;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends ha.g implements ListIterator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f38001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f38002e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public f(h hVar, int i11) {
        super(6);
        int size = hVar.size();
        if (i11 < 0 || i11 > size) {
            throw new IndexOutOfBoundsException(hg.c(i11, size, "index"));
        }
        this.f38000c = size;
        this.f38001d = i11;
        this.f38002e = hVar;
    }

    public final Object a(int i11) {
        return this.f38002e.get(i11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f38001d < this.f38000c;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f38001d > 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f38001d;
        this.f38001d = i11 + 1;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f38001d;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f38001d - 1;
        this.f38001d = i11;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f38001d - 1;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
