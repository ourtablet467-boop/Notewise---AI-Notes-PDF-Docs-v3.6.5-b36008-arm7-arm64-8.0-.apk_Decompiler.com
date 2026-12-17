package uc;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Spliterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class m extends AbstractCollection {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f41248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Collection f41249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f41250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Collection f41251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f41252f;

    public m(q qVar, Object obj, Collection collection, m mVar) {
        this.f41252f = qVar;
        this.f41248b = obj;
        this.f41249c = collection;
        this.f41250d = mVar;
        this.f41251e = mVar == null ? null : mVar.f41249c;
    }

    public final void a() {
        m mVar = this.f41250d;
        if (mVar != null) {
            mVar.a();
        } else {
            this.f41252f.f41291g.put(this.f41248b, this.f41249c);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        b();
        boolean zIsEmpty = this.f41249c.isEmpty();
        boolean zAdd = this.f41249c.add(obj);
        if (zAdd) {
            this.f41252f.f41292h++;
            if (zIsEmpty) {
                a();
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f41249c.addAll(collection);
        if (zAddAll) {
            this.f41252f.f41292h += this.f41249c.size() - size;
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void b() {
        Collection collection;
        m mVar = this.f41250d;
        if (mVar != null) {
            mVar.b();
            if (mVar.f41249c != this.f41251e) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (this.f41249c.isEmpty() && (collection = (Collection) this.f41252f.f41291g.get(this.f41248b)) != null) {
                this.f41249c = collection;
            }
        }
    }

    public final void c() {
        m mVar = this.f41250d;
        if (mVar != null) {
            mVar.c();
        } else {
            if (this.f41249c.isEmpty()) {
                this.f41252f.f41291g.remove(this.f41248b);
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f41249c.clear();
        this.f41252f.f41292h -= size;
        c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        b();
        return this.f41249c.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        b();
        return this.f41249c.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        b();
        return this.f41249c.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        b();
        return this.f41249c.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        b();
        return new com.google.android.gms.internal.mlkit_vision_digital_ink.x2(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        b();
        boolean zRemove = this.f41249c.remove(obj);
        if (zRemove) {
            this.f41252f.f41292h--;
            c();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f41249c.removeAll(collection);
        if (zRemoveAll) {
            this.f41252f.f41292h += this.f41249c.size() - size;
            c();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.f41249c.retainAll(collection);
        if (zRetainAll) {
            this.f41252f.f41292h += this.f41249c.size() - size;
            c();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        b();
        return this.f41249c.size();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Spliterator spliterator() {
        b();
        return this.f41249c.spliterator();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        b();
        return this.f41249c.toString();
    }
}
