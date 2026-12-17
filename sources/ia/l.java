package ia;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object[] f23252g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f23253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Object[] f23254f;

    static {
        Object[] objArr = new Object[0];
        f23252g = objArr;
        new l(objArr, objArr);
    }

    public l(Object[] objArr, Object[] objArr2) {
        this.f23253e = objArr;
        this.f23254f = objArr2;
    }

    @Override // ia.e
    public final int a(Object[] objArr) {
        System.arraycopy(this.f23253e, 0, objArr, 0, 0);
        return 0;
    }

    @Override // ia.e
    public final int b() {
        return 0;
    }

    @Override // ia.e
    public final int c() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Object obj2;
        if (obj != null) {
            Object[] objArr = this.f23254f;
            if (objArr.length != 0) {
                Integer.rotateLeft((int) (((long) obj.hashCode()) * (-862048943)), 15);
                do {
                    obj2 = objArr[0];
                    if (obj2 == null) {
                    }
                } while (!obj2.equals(obj));
                return true;
            }
        }
        return false;
    }

    @Override // ia.e
    public final Object[] d() {
        return this.f23253e;
    }

    @Override // ia.i
    public final h f() {
        return h.f(this.f23253e, 0);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return e().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 0;
    }
}
