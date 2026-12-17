package ia;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f23241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f23242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f23243f;

    public g(h hVar, int i11, int i12) {
        this.f23243f = hVar;
        this.f23241d = i11;
        this.f23242e = i12;
    }

    @Override // ia.e
    public final int b() {
        return this.f23243f.c() + this.f23241d + this.f23242e;
    }

    @Override // ia.e
    public final int c() {
        return this.f23243f.c() + this.f23241d;
    }

    @Override // ia.e
    public final Object[] d() {
        return this.f23243f.d();
    }

    @Override // ia.h, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final h subList(int i11, int i12) {
        a.e(i11, i12, this.f23242e);
        int i13 = this.f23241d;
        return this.f23243f.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.List
    public final Object get(int i11) {
        a.d(i11, this.f23242e);
        return this.f23243f.get(i11 + this.f23241d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f23242e;
    }
}
