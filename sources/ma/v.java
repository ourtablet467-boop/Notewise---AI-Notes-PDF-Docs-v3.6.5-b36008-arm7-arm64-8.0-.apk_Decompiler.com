package ma;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class v extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object f29082e;

    public v(Object obj) {
        obj.getClass();
        this.f29082e = obj;
    }

    @Override // ma.f
    public final int a(Object[] objArr) {
        objArr[0] = this.f29082e;
        return 1;
    }

    @Override // ma.f, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f29082e.equals(obj);
    }

    @Override // ma.f
    public final boolean d() {
        return false;
    }

    @Override // ma.l, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f29082e.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new n(this.f29082e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return df.f.l("[", this.f29082e.toString(), "]");
    }
}
