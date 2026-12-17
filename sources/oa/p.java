package oa;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p extends j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient la.ya f32287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient q f32288e;

    public p(la.ya yaVar, q qVar) {
        this.f32287d = yaVar;
        this.f32288e = qVar;
    }

    @Override // oa.e
    public final int a(Object[] objArr) {
        return this.f32288e.a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f32287d.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f32288e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        this.f32287d.getClass();
        return 1;
    }
}
