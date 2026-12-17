package na;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class hi extends ii {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f30179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f30180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ii f30181f;

    public hi(ii iiVar, int i11, int i12) {
        this.f30181f = iiVar;
        this.f30179d = i11;
        this.f30180e = i12;
    }

    @Override // na.mh
    public final Object[] a() {
        return this.f30181f.a();
    }

    @Override // na.mh
    public final int b() {
        return this.f30181f.b() + this.f30179d;
    }

    @Override // na.mh
    public final int c() {
        return this.f30181f.b() + this.f30179d + this.f30180e;
    }

    @Override // na.ii, java.util.List
    /* JADX INFO: renamed from: e */
    public final ii subList(int i11, int i12) {
        lc.b(i11, i12, this.f30180e);
        int i13 = this.f30179d;
        return this.f30181f.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.List
    public final Object get(int i11) {
        lc.a(i11, this.f30180e);
        return this.f30181f.get(i11 + this.f30179d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f30180e;
    }
}
