package ka;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient l f26206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient k f26207e;

    public j(l lVar, k kVar) {
        this.f26206d = lVar;
        this.f26207e = kVar;
    }

    @Override // ka.a
    public final int a(Object[] objArr) {
        return this.f26207e.a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f26206d.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f26207e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f26206d.f26217g;
    }
}
