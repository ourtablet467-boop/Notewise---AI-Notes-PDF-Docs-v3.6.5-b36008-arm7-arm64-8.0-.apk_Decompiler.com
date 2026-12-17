package q40;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends p40.f implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f36499c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f36500b;

    static {
        f fVar = f.f36483o;
        f36499c = new i(f.f36483o);
    }

    public i(f backing) {
        Intrinsics.checkNotNullParameter(backing, "backing");
        this.f36500b = backing;
    }

    @Override // p40.f
    public final int a() {
        return this.f36500b.f36492j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        return this.f36500b.a(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.f36500b.d();
        return super.addAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f36500b.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f36500b.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f36500b.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        f map = this.f36500b;
        map.getClass();
        Intrinsics.checkNotNullParameter(map, "map");
        return new d(map, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        f fVar = this.f36500b;
        fVar.d();
        int i11 = fVar.i(obj);
        if (i11 < 0) {
            return false;
        }
        fVar.m(i11);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.f36500b.d();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.f36500b.d();
        return super.retainAll(elements);
    }

    public i() {
        this(new f());
    }
}
