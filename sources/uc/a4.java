package uc;

import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a4 extends d2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object[] f41119i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a4 f41120j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f41121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f41122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient Object[] f41123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f41124h;

    static {
        Object[] objArr = new Object[0];
        f41119i = objArr;
        f41120j = new a4(objArr, 0, objArr, 0);
    }

    public a4(Object[] objArr, int i11, Object[] objArr2, int i12) {
        this.f41121e = objArr;
        this.f41122f = i11;
        this.f41123g = objArr2;
        this.f41124h = i12;
    }

    @Override // uc.x0
    public final int b(Object[] objArr, int i11) {
        Object[] objArr2 = this.f41121e;
        System.arraycopy(objArr2, 0, objArr, i11, objArr2.length);
        return i11 + objArr2.length;
    }

    @Override // uc.x0
    public final Object[] c() {
        return this.f41121e;
    }

    @Override // uc.x0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f41123g;
            if (objArr.length != 0) {
                int iJ = c0.J(obj.hashCode());
                while (true) {
                    int i11 = iJ & this.f41124h;
                    Object obj2 = objArr[i11];
                    if (obj2 == null) {
                        break;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iJ = i11 + 1;
                }
            }
        }
        return false;
    }

    @Override // uc.x0
    public final int d() {
        return this.f41121e.length;
    }

    @Override // uc.x0
    public final int e() {
        return 0;
    }

    @Override // uc.x0
    public final boolean f() {
        return false;
    }

    @Override // uc.x0
    /* JADX INFO: renamed from: g */
    public final e5 iterator() {
        Object[] objArr = this.f41121e;
        if (objArr.length != 0) {
            return new q2(objArr, 0);
        }
        tc.b.l(0, objArr.length);
        return q2.f41295e;
    }

    @Override // uc.h2, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f41122f;
    }

    @Override // uc.h2
    public final boolean o() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f41121e.length;
    }

    @Override // uc.x0, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Spliterator spliterator() {
        return Spliterators.spliterator(this.f41121e, 1297);
    }

    @Override // uc.d2
    public final f1 x() {
        return this.f41123g.length == 0 ? w3.f41348e : new s1(this, this.f41121e);
    }
}
