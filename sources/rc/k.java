package rc;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object[] f38015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f38016h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f38017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Object[] f38018f;

    static {
        Object[] objArr = new Object[0];
        f38015g = objArr;
        f38016h = new k(objArr, objArr);
    }

    public k(Object[] objArr, Object[] objArr2) {
        this.f38017e = objArr;
        this.f38018f = objArr2;
    }

    @Override // rc.e
    public final int a(Object[] objArr) {
        System.arraycopy(this.f38017e, 0, objArr, 0, 0);
        return 0;
    }

    @Override // rc.e
    public final int b() {
        return 0;
    }

    @Override // rc.e
    public final int c() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            int length = this.f38018f.length;
        }
        return false;
    }

    @Override // rc.e
    public final Object[] d() {
        return this.f38017e;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        j jVar = this.f38012c;
        if (jVar == null) {
            f fVar = h.f38010c;
            jVar = j.f38013e;
            this.f38012c = jVar;
        }
        return jVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 0;
    }
}
