package oa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f32304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f32305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f32306f = 1;

    public q(Object[] objArr, int i11) {
        this.f32304d = objArr;
        this.f32305e = i11;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        na.zc.a(i11, this.f32306f);
        Object obj = this.f32304d[i11 + i11 + this.f32305e];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32306f;
    }
}
