package ha;

import la.aa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f22158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f22159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f22160f;

    public d(e eVar, int i11, int i12) {
        this.f22160f = eVar;
        this.f22158d = i11;
        this.f22159e = i12;
    }

    @Override // ha.a
    public final Object[] a() {
        return this.f22160f.a();
    }

    @Override // ha.a
    public final int b() {
        return this.f22160f.b() + this.f22158d;
    }

    @Override // ha.a
    public final int c() {
        return this.f22160f.b() + this.f22158d + this.f22159e;
    }

    @Override // ha.e, java.util.List
    /* JADX INFO: renamed from: f */
    public final e subList(int i11, int i12) {
        aa.b(i11, i12, this.f22159e);
        int i13 = this.f22158d;
        return this.f22160f.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.List
    public final Object get(int i11) {
        aa.a(i11, this.f22159e);
        return this.f22160f.get(i11 + this.f22158d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22159e;
    }
}
