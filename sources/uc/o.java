package uc;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class o extends m implements List {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f41269g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, Object obj, List list, m mVar) {
        super(qVar, obj, list, mVar);
        this.f41269g = qVar;
    }

    @Override // java.util.List
    public final void add(int i11, Object obj) {
        b();
        boolean zIsEmpty = this.f41249c.isEmpty();
        ((List) this.f41249c).add(i11, obj);
        this.f41269g.f41292h++;
        if (zIsEmpty) {
            a();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i11, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.f41249c).addAll(i11, collection);
        if (zAddAll) {
            this.f41269g.f41292h += this.f41249c.size() - size;
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        b();
        return ((List) this.f41249c).get(i11);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        return ((List) this.f41249c).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        return ((List) this.f41249c).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        b();
        return new n(this);
    }

    @Override // java.util.List
    public final Object remove(int i11) {
        b();
        Object objRemove = ((List) this.f41249c).remove(i11);
        this.f41269g.f41292h--;
        c();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i11, Object obj) {
        b();
        return ((List) this.f41249c).set(i11, obj);
    }

    @Override // java.util.List
    public final List subList(int i11, int i12) {
        b();
        List listSubList = ((List) this.f41249c).subList(i11, i12);
        m mVar = this.f41250d;
        if (mVar == null) {
            mVar = this;
        }
        boolean z5 = listSubList instanceof RandomAccess;
        q qVar = this.f41269g;
        Object obj = this.f41248b;
        return z5 ? new j(qVar, obj, listSubList, mVar) : new o(qVar, obj, listSubList, mVar);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i11) {
        b();
        return new n(this, i11);
    }
}
