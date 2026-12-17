package rc;

import na.hg;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f38004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f38005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f38006f;

    public g(h hVar, int i11, int i12) {
        this.f38006f = hVar;
        this.f38004d = i11;
        this.f38005e = i12;
    }

    @Override // rc.e
    public final int b() {
        return this.f38006f.c() + this.f38004d + this.f38005e;
    }

    @Override // rc.e
    public final int c() {
        return this.f38006f.c() + this.f38004d;
    }

    @Override // rc.e
    public final Object[] d() {
        return this.f38006f.d();
    }

    @Override // rc.h, java.util.List
    /* JADX INFO: renamed from: e */
    public final h subList(int i11, int i12) {
        hg.b(i11, i12, this.f38005e);
        int i13 = this.f38004d;
        return this.f38006f.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.List
    public final Object get(int i11) {
        hg.a(i11, this.f38005e);
        return this.f38006f.get(i11 + this.f38004d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f38005e;
    }
}
