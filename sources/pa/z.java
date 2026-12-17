package pa;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z extends p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient la.ya f35276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient a0 f35277e;

    public z(la.ya yaVar, a0 a0Var) {
        this.f35276d = yaVar;
        this.f35277e = a0Var;
    }

    @Override // pa.k
    public final int a(Object[] objArr) {
        return this.f35277e.a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f35276d.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f35277e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }
}
