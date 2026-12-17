package j50;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import p40.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24829b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Iterator f24831d;

    public b(Iterator iterator) {
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        this.f24831d = iterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        switch (this.f24829b) {
            case 0:
                break;
            case 1:
                return this.f24830c > 0 && this.f24831d.hasNext();
            default:
                return this.f24831d.hasNext();
        }
        while (true) {
            int i11 = this.f24830c;
            it = this.f24831d;
            if (i11 <= 0 || !it.hasNext()) {
                break;
            }
            it.next();
            this.f24830c--;
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it;
        switch (this.f24829b) {
            case 0:
                break;
            case 1:
                int i11 = this.f24830c;
                if (i11 == 0) {
                    throw new NoSuchElementException();
                }
                this.f24830c = i11 - 1;
                return this.f24831d.next();
            default:
                int i12 = this.f24830c;
                this.f24830c = i12 + 1;
                if (i12 >= 0) {
                    return new w(i12, this.f24831d.next());
                }
                p40.m.k();
                throw null;
        }
        while (true) {
            int i13 = this.f24830c;
            it = this.f24831d;
            if (i13 <= 0 || !it.hasNext()) {
                break;
            }
            it.next();
            this.f24830c--;
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f24829b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(c cVar, byte b11) {
        this.f24830c = cVar.f24834c;
        this.f24831d = cVar.f24833b.iterator();
    }

    public b(c cVar) {
        this.f24831d = cVar.f24833b.iterator();
        this.f24830c = cVar.f24834c;
    }
}
