package ka;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import na.y0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends ha.g implements ListIterator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f26190e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, int i11) {
        super(1);
        int size = dVar.size();
        y0.b(i11, size);
        this.f26188c = size;
        this.f26189d = i11;
        this.f26190e = dVar;
    }

    public final Object a(int i11) {
        return this.f26190e.get(i11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f26189d < this.f26188c;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f26189d > 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f26189d;
        this.f26189d = i11 + 1;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f26189d;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f26189d - 1;
        this.f26189d = i11;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f26189d - 1;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
