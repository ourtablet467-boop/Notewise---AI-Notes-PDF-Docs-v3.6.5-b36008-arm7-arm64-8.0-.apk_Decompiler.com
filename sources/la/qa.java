package la;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class qa extends ra {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f27543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f27544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ra f27545f;

    public qa(ra raVar, int i11, int i12) {
        this.f27545f = raVar;
        this.f27543d = i11;
        this.f27544e = i12;
    }

    @Override // la.k9
    public final int b() {
        return this.f27545f.c() + this.f27543d + this.f27544e;
    }

    @Override // la.k9
    public final int c() {
        return this.f27545f.c() + this.f27543d;
    }

    @Override // la.k9
    public final Object[] d() {
        return this.f27545f.d();
    }

    @Override // la.ra, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final ra subList(int i11, int i12) {
        na.ma.b(i11, i12, this.f27544e);
        int i13 = this.f27543d;
        return this.f27545f.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.List
    public final Object get(int i11) {
        na.ma.a(i11, this.f27544e);
        return this.f27545f.get(i11 + this.f27543d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27544e;
    }
}
