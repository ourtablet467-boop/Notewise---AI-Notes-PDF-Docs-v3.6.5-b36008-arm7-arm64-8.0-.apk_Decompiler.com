package pa;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class w extends o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final w f35050f = new w(new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f35051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f35052e;

    public w(Object[] objArr, int i11) {
        this.f35051d = objArr;
        this.f35052e = i11;
    }

    @Override // pa.o, pa.k
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f35051d;
        int i11 = this.f35052e;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // pa.k
    public final int b() {
        return this.f35052e;
    }

    @Override // pa.k
    public final int c() {
        return 0;
    }

    @Override // pa.k
    public final Object[] d() {
        return this.f35051d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        na.ve.a(i11, this.f35052e);
        Object obj = this.f35051d[i11];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f35052e;
    }
}
