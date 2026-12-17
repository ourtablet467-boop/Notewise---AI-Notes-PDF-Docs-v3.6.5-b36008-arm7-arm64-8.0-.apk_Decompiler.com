package p40;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends c60.i implements ListIterator {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f34248e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, int i11) {
        super(dVar, 5);
        this.f34248e = dVar;
        int iA = dVar.a();
        if (i11 < 0 || i11 > iA) {
            throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", iA, ", size: "));
        }
        this.f4131c = i11;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f4131c > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f4131c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f4131c - 1;
        this.f4131c = i11;
        return this.f34248e.get(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f4131c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
