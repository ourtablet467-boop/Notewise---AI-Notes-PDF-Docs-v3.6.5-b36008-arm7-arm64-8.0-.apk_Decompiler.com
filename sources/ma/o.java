package ma;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o extends i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f28833f = new o(new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f28834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f28835e;

    public o(Object[] objArr, int i11) {
        this.f28834d = objArr;
        this.f28835e = i11;
    }

    @Override // ma.i, ma.f
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f28834d;
        int i11 = this.f28835e;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // ma.f
    public final int b() {
        return this.f28835e;
    }

    @Override // ma.f
    public final int c() {
        return 0;
    }

    @Override // ma.f
    public final Object[] e() {
        return this.f28834d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        t0.h(i11, this.f28835e);
        Object obj = this.f28834d[i11];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f28835e;
    }
}
