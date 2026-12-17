package ka;

import java.util.Objects;
import na.y0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f26199f = new g(new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f26200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f26201e;

    public g(Object[] objArr, int i11) {
        this.f26200d = objArr;
        this.f26201e = i11;
    }

    @Override // ka.d, ka.a
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f26200d;
        int i11 = this.f26201e;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // ka.a
    public final int b() {
        return this.f26201e;
    }

    @Override // ka.a
    public final int c() {
        return 0;
    }

    @Override // ka.a
    public final Object[] d() {
        return this.f26200d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        y0.a(i11, this.f26201e);
        Object obj = this.f26200d[i11];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26201e;
    }
}
