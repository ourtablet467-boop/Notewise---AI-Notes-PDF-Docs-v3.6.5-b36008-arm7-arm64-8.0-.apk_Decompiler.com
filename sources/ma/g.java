package ma;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends w implements ListIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f28743d;

    public g(i iVar, int i11) {
        int size = iVar.size();
        t0.q(i11, size);
        this.f28741b = size;
        this.f28742c = i11;
        this.f28743d = iVar;
    }

    public final Object a(int i11) {
        return this.f28743d.get(i11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f28742c < this.f28741b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f28742c > 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f28742c;
        this.f28742c = i11 + 1;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f28742c;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f28742c - 1;
        this.f28742c = i11;
        return a(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f28742c - 1;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
