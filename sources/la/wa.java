package la;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class wa extends sa {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient ya f27598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient xa f27599e;

    public wa(ya yaVar, xa xaVar) {
        this.f27598d = yaVar;
        this.f27599e = xaVar;
    }

    @Override // la.k9
    public final int a(Object[] objArr) {
        return this.f27599e.a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f27598d.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f27599e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        this.f27598d.getClass();
        return 1;
    }
}
