package ma;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f28749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f28750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f28751f;

    public h(i iVar, int i11, int i12) {
        this.f28751f = iVar;
        this.f28749d = i11;
        this.f28750e = i12;
    }

    @Override // ma.f
    public final int b() {
        return this.f28751f.c() + this.f28749d + this.f28750e;
    }

    @Override // ma.f
    public final int c() {
        return this.f28751f.c() + this.f28749d;
    }

    @Override // ma.f
    public final Object[] e() {
        return this.f28751f.e();
    }

    @Override // ma.i, java.util.List
    /* JADX INFO: renamed from: f */
    public final i subList(int i11, int i12) {
        t0.w(i11, i12, this.f28750e);
        int i13 = this.f28749d;
        return this.f28751f.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.List
    public final Object get(int i11) {
        t0.h(i11, this.f28750e);
        return this.f28751f.get(i11 + this.f28749d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f28750e;
    }
}
