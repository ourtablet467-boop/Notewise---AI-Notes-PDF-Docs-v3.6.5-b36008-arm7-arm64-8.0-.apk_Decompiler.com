package uc;

import java.util.ListIterator;
import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class w3 extends f1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w3 f41348e = new w3(new Object[0]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f41349d;

    public w3(Object[] objArr) {
        this.f41349d = objArr;
    }

    @Override // uc.f1, uc.x0
    public final int b(Object[] objArr, int i11) {
        Object[] objArr2 = this.f41349d;
        System.arraycopy(objArr2, 0, objArr, i11, objArr2.length);
        return i11 + objArr2.length;
    }

    @Override // uc.x0
    public final Object[] c() {
        return this.f41349d;
    }

    @Override // uc.x0
    public final int d() {
        return this.f41349d.length;
    }

    @Override // uc.x0
    public final int e() {
        return 0;
    }

    @Override // uc.x0
    public final boolean f() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        return this.f41349d[i11];
    }

    @Override // uc.f1, java.util.List
    public final ListIterator listIterator(int i11) {
        Object[] objArr = this.f41349d;
        if (objArr.length != 0) {
            return new q2(objArr, i11);
        }
        tc.b.l(i11, objArr.length);
        return q2.f41295e;
    }

    @Override // uc.f1
    /* JADX INFO: renamed from: p */
    public final a listIterator(int i11) {
        Object[] objArr = this.f41349d;
        if (objArr.length != 0) {
            return new q2(objArr, i11);
        }
        tc.b.l(i11, objArr.length);
        return q2.f41295e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f41349d.length;
    }

    @Override // uc.f1, uc.x0, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Spliterator spliterator() {
        return Spliterators.spliterator(this.f41349d, 1296);
    }
}
