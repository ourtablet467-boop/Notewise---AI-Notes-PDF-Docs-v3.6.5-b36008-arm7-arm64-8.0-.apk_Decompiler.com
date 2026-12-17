package oa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f32004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f32005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f32006f;

    public h(i iVar, int i11, int i12) {
        this.f32006f = iVar;
        this.f32004d = i11;
        this.f32005e = i12;
    }

    @Override // oa.e
    public final int b() {
        return this.f32006f.c() + this.f32004d + this.f32005e;
    }

    @Override // oa.e
    public final int c() {
        return this.f32006f.c() + this.f32004d;
    }

    @Override // oa.e
    public final Object[] d() {
        return this.f32006f.d();
    }

    @Override // oa.i, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final i subList(int i11, int i12) {
        na.zc.b(i11, i12, this.f32005e);
        int i13 = this.f32004d;
        return this.f32006f.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.List
    public final Object get(int i11) {
        na.zc.a(i11, this.f32005e);
        return this.f32006f.get(i11 + this.f32004d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32005e;
    }
}
