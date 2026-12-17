package uc;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class e4 extends AbstractCollection implements Set {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f41176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final tc.p f41177c;

    public e4(Set set, tc.p pVar) {
        this.f41176b = set;
        this.f41177c = pVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        tc.b.e(this.f41177c.apply(obj));
        return this.f41176b.add(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            tc.b.e(this.f41177c.apply(it.next()));
        }
        return this.f41176b.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Set set = this.f41176b;
        tc.p pVar = this.f41177c;
        if (set != null) {
            set.removeIf(pVar);
            return;
        }
        Iterator it = set.iterator();
        pVar.getClass();
        while (true) {
            while (it.hasNext()) {
                if (pVar.apply(it.next())) {
                    it.remove();
                }
            }
            return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        boolean zContains;
        Set set = this.f41176b;
        set.getClass();
        try {
            zContains = set.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            zContains = false;
        }
        if (zContains) {
            return this.f41177c.apply(obj);
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return c0.n(this, obj);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        consumer.getClass();
        this.f41176b.forEach(new rs.k(3, this, consumer));
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return c0.x(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        Iterator it = this.f41176b.iterator();
        tc.p pVar = this.f41177c;
        tc.b.k(pVar, "predicate");
        boolean z5 = false;
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            if (pVar.apply(it.next())) {
                break;
            }
            i11++;
        }
        if (i11 != -1) {
            z5 = true;
        }
        return true ^ z5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        Iterator it = this.f41176b.iterator();
        it.getClass();
        tc.p pVar = this.f41177c;
        pVar.getClass();
        return new p2(it, pVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        return contains(obj) && this.f41176b.remove(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        Objects.requireNonNull(collection);
        return removeIf(new bt.y(1, collection));
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        predicate.getClass();
        return this.f41176b.removeIf(new ay.m(6, this, predicate));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        return removeIf(new bt.y(2, collection));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Iterator it = this.f41176b.iterator();
        int i11 = 0;
        while (true) {
            while (it.hasNext()) {
                if (this.f41177c.apply(it.next())) {
                    i11++;
                }
            }
            return i11;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Spliterator spliterator() {
        Spliterator spliterator = this.f41176b.spliterator();
        spliterator.getClass();
        tc.p pVar = this.f41177c;
        pVar.getClass();
        return new f0(spliterator, pVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        Iterator it = iterator();
        ArrayList arrayList = new ArrayList();
        c0.b(arrayList, it);
        return arrayList.toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        Iterator it = iterator();
        ArrayList arrayList = new ArrayList();
        c0.b(arrayList, it);
        return arrayList.toArray(objArr);
    }
}
