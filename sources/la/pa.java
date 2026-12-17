package la;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class pa extends ha.g implements ListIterator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ra f27535e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public pa(ra raVar, int i11) {
        super(2);
        int size = raVar.size();
        if (i11 < 0 || i11 > size) {
            throw new IndexOutOfBoundsException(na.ma.c(i11, size, "index"));
        }
        this.f27533c = size;
        this.f27534d = i11;
        this.f27535e = raVar;
    }

    public final Object a(int i11) {
        return this.f27535e.get(i11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f27534d < this.f27533c;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f27534d > 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f27534d;
        this.f27534d = i11 + 1;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f27534d;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f27534d - 1;
        this.f27534d = i11;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f27534d - 1;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
