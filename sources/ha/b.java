package ha;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import la.aa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends g implements ListIterator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f22156e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b(e eVar, int i11) {
        super(0);
        int size = eVar.size();
        if (i11 < 0 || i11 > size) {
            throw new IndexOutOfBoundsException(aa.c(i11, size, "index"));
        }
        this.f22154c = size;
        this.f22155d = i11;
        this.f22156e = eVar;
    }

    public final Object a(int i11) {
        return this.f22156e.get(i11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f22155d < this.f22154c;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f22155d > 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f22155d;
        this.f22155d = i11 + 1;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f22155d;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f22155d - 1;
        this.f22155d = i11;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f22155d - 1;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
