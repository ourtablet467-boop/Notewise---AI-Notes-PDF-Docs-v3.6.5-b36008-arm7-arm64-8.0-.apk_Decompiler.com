package ma;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient t f29039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient s f29040f;

    public r(t tVar, s sVar) {
        this.f29039e = tVar;
        this.f29040f = sVar;
    }

    @Override // ma.f
    public final int a(Object[] objArr) {
        return this.f29040f.a(objArr);
    }

    @Override // ma.f, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f29039e.get(obj) != null;
    }

    @Override // ma.f
    public final boolean d() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f29040f.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f29039e.f29063g;
    }
}
