package p40;

import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 implements ListIterator, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ListIterator f34249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k50.g f34250c;

    public b0(k50.g gVar, int i11) {
        this.f34250c = gVar;
        List list = (List) gVar.f25843c;
        if (i11 >= 0 && i11 <= gVar.a()) {
            this.f34249b = list.listIterator(gVar.a() - i11);
            return;
        }
        StringBuilder sbM = a2.b.m(i11, "Position index ", " must be in range [");
        sbM.append(new h50.f(0, gVar.a(), 1));
        sbM.append("].");
        throw new IndexOutOfBoundsException(sbM.toString());
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f34249b.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f34249b.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.f34249b.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return m.f(this.f34250c) - this.f34249b.previousIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.f34249b.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return m.f(this.f34250c) - this.f34249b.nextIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
