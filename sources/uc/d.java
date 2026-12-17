package uc;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f41152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f41153c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Collection f41154d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f41155e = r2.f41300b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f41156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f41157g;

    public d(q qVar, int i11) {
        this.f41157g = i11;
        this.f41156f = qVar;
        this.f41152b = qVar.f41291g.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f41152b.hasNext() || this.f41155e.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f41155e.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f41152b.next();
            this.f41153c = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f41154d = collection;
            this.f41155e = collection.iterator();
        }
        Object obj = this.f41153c;
        Object next = this.f41155e.next();
        switch (this.f41157g) {
            case 0:
                break;
            default:
                next = new y0(obj, next);
                break;
        }
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f41155e.remove();
        Collection collection = this.f41154d;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f41152b.remove();
        }
        this.f41156f.f41292h--;
    }
}
