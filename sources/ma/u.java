package ma;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u extends l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object[] f29074j;
    public static final u k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f29075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f29076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient Object[] f29077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f29078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final transient int f29079i;

    static {
        Object[] objArr = new Object[0];
        f29074j = objArr;
        k = new u(0, 0, 0, objArr, objArr);
    }

    public u(int i11, int i12, int i13, Object[] objArr, Object[] objArr2) {
        this.f29075e = objArr;
        this.f29076f = i11;
        this.f29077g = objArr2;
        this.f29078h = i12;
        this.f29079i = i13;
    }

    @Override // ma.f
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f29075e;
        int i11 = this.f29079i;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // ma.f
    public final int b() {
        return this.f29079i;
    }

    @Override // ma.f
    public final int c() {
        return 0;
    }

    @Override // ma.f, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f29077g;
            if (objArr.length != 0) {
                int iL = t0.l(obj);
                while (true) {
                    int i11 = iL & this.f29078h;
                    Object obj2 = objArr[i11];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iL = i11 + 1;
                }
            }
        }
        return false;
    }

    @Override // ma.f
    public final boolean d() {
        return false;
    }

    @Override // ma.f
    public final Object[] e() {
        return this.f29075e;
    }

    @Override // ma.l, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f29076f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        i oVar = this.f28795c;
        if (oVar == null) {
            g gVar = i.f28755c;
            int i11 = this.f29079i;
            oVar = i11 == 0 ? o.f28833f : new o(this.f29075e, i11);
            this.f28795c = oVar;
        }
        return oVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f29079i;
    }
}
