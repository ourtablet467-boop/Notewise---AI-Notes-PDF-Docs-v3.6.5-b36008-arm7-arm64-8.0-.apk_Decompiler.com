package uc;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class b3 extends AbstractList {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f41134b;

    public b3(List list) {
        list.getClass();
        this.f41134b = list;
    }

    public final int a(int i11) {
        int size = this.f41134b.size();
        tc.b.l(i11, size);
        return size - i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        this.f41134b.add(a(i11), obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f41134b.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        List list = this.f41134b;
        int size = list.size();
        tc.b.h(i11, size);
        return list.get((size - 1) - i11);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i11) {
        return new a3(this, this.f41134b.listIterator(a(i11)));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i11) {
        List list = this.f41134b;
        int size = list.size();
        tc.b.h(i11, size);
        return list.remove((size - 1) - i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i11, int i12) {
        subList(i11, i12).clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        List list = this.f41134b;
        int size = list.size();
        tc.b.h(i11, size);
        return list.set((size - 1) - i11, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f41134b.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i11, int i12) {
        List list = this.f41134b;
        tc.b.m(i11, i12, list.size());
        return c0.H(list.subList(a(i12), a(i11)));
    }
}
