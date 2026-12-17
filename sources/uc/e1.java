package uc;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e1 extends f1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f41170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f41171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f1 f41172f;

    public e1(f1 f1Var, int i11, int i12) {
        this.f41172f = f1Var;
        this.f41170d = i11;
        this.f41171e = i12;
    }

    @Override // uc.f1, java.util.List
    /* JADX INFO: renamed from: G */
    public final f1 subList(int i11, int i12) {
        tc.b.m(i11, i12, this.f41171e);
        int i13 = this.f41170d;
        return this.f41172f.subList(i11 + i13, i12 + i13);
    }

    @Override // uc.x0
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        tc.b.h(i11, this.f41171e);
        return this.f41172f.get(i11 + this.f41170d);
    }

    @Override // uc.x0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // uc.f1, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f41171e;
    }

    @Override // uc.f1, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i11) {
        return listIterator(i11);
    }
}
