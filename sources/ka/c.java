package ka;

import na.y0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f26191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f26192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f26193f;

    public c(d dVar, int i11, int i12) {
        this.f26193f = dVar;
        this.f26191d = i11;
        this.f26192e = i12;
    }

    @Override // ka.a
    public final int b() {
        return this.f26193f.c() + this.f26191d + this.f26192e;
    }

    @Override // ka.a
    public final int c() {
        return this.f26193f.c() + this.f26191d;
    }

    @Override // ka.a
    public final Object[] d() {
        return this.f26193f.d();
    }

    @Override // ka.d, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final d subList(int i11, int i12) {
        y0.c(i11, i12, this.f26192e);
        int i13 = this.f26191d;
        return this.f26193f.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.List
    public final Object get(int i11) {
        y0.a(i11, this.f26192e);
        return this.f26193f.get(i11 + this.f26191d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26192e;
    }
}
