package pa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n extends o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f34833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f34834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f34835f;

    public n(o oVar, int i11, int i12) {
        this.f34835f = oVar;
        this.f34833d = i11;
        this.f34834e = i12;
    }

    @Override // pa.k
    public final int b() {
        return this.f34835f.c() + this.f34833d + this.f34834e;
    }

    @Override // pa.k
    public final int c() {
        return this.f34835f.c() + this.f34833d;
    }

    @Override // pa.k
    public final Object[] d() {
        return this.f34835f.d();
    }

    @Override // pa.o, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final o subList(int i11, int i12) {
        na.ve.b(i11, i12, this.f34834e);
        int i13 = this.f34833d;
        return this.f34835f.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.List
    public final Object get(int i11) {
        na.ve.a(i11, this.f34834e);
        return this.f34835f.get(i11 + this.f34833d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f34834e;
    }
}
