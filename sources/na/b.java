package na;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends ii {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f29999f = new b(new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f30000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f30001e;

    public b(Object[] objArr, int i11) {
        this.f30000d = objArr;
        this.f30001e = i11;
    }

    @Override // na.mh
    public final Object[] a() {
        return this.f30000d;
    }

    @Override // na.mh
    public final int b() {
        return 0;
    }

    @Override // na.mh
    public final int c() {
        return this.f30001e;
    }

    @Override // na.ii, na.mh
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.f30000d;
        int i11 = this.f30001e;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        lc.a(i11, this.f30001e);
        Object obj = this.f30000d[i11];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f30001e;
    }
}
