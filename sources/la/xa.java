package la;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class xa extends ra {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f27605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f27606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f27607f = 1;

    public xa(Object[] objArr, int i11) {
        this.f27605d = objArr;
        this.f27606e = i11;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        na.ma.a(i11, this.f27607f);
        Object obj = this.f27605d[i11 + i11 + this.f27606e];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27607f;
    }
}
