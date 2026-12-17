package j50;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f24858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f24859c;

    public n(m mVar) {
        this.f24859c = mVar;
        this.f24858b = ((i) mVar.f24856b).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f24858b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f24859c.f24857c.invoke(this.f24858b.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
