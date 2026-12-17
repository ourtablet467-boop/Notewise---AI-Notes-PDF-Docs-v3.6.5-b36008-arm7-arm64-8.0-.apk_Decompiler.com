package na;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient la.ya f30111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient f f30112e;

    public e(la.ya yaVar, f fVar) {
        this.f30111d = yaVar;
        this.f30112e = fVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f30111d.get(obj) != null;
    }

    @Override // na.mh
    public final int d(Object[] objArr) {
        return this.f30112e.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f30112e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }
}
