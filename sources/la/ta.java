package la;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class ta extends ra {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ta f27569f = new ta(new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f27570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f27571e;

    public ta(Object[] objArr, int i11) {
        this.f27570d = objArr;
        this.f27571e = i11;
    }

    @Override // la.ra, la.k9
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f27570d;
        int i11 = this.f27571e;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // la.k9
    public final int b() {
        return this.f27571e;
    }

    @Override // la.k9
    public final int c() {
        return 0;
    }

    @Override // la.k9
    public final Object[] d() {
        return this.f27570d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        na.ma.a(i11, this.f27571e);
        Object obj = this.f27570d[i11];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27571e;
    }
}
