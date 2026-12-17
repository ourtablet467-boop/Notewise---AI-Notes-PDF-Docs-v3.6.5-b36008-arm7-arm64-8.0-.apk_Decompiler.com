package oa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m extends i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f32249f = new m(new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f32250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f32251e;

    public m(Object[] objArr, int i11) {
        this.f32250d = objArr;
        this.f32251e = i11;
    }

    @Override // oa.i, oa.e
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f32250d;
        int i11 = this.f32251e;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // oa.e
    public final int b() {
        return this.f32251e;
    }

    @Override // oa.e
    public final int c() {
        return 0;
    }

    @Override // oa.e
    public final Object[] d() {
        return this.f32250d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        na.zc.a(i11, this.f32251e);
        Object obj = this.f32250d[i11];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32251e;
    }
}
