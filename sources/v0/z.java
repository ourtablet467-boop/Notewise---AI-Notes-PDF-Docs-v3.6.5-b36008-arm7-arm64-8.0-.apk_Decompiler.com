package v0;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d50.a f41927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f41928c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f41929d;

    public z(s0 s0Var, d50.a aVar) {
        this.f41927b = aVar;
        this.f41929d = s0Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f41929d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object next = this.f41929d.next();
        Iterator it = (Iterator) this.f41927b.invoke(next);
        ArrayList arrayList = this.f41928c;
        if (it != null && it.hasNext()) {
            arrayList.add(this.f41929d);
            this.f41929d = it;
            return next;
        }
        while (!this.f41929d.hasNext() && !arrayList.isEmpty()) {
            this.f41929d = (Iterator) p40.p.E(arrayList);
            p40.n.p(arrayList);
        }
        return next;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
