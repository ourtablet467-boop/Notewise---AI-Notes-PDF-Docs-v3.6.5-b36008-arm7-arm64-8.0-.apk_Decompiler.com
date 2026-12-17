package ma;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f29048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f29049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f29050f;

    public s(int i11, int i12, Object[] objArr) {
        this.f29048d = objArr;
        this.f29049e = i11;
        this.f29050f = i12;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        t0.h(i11, this.f29050f);
        Object obj = this.f29048d[i11 + i11 + this.f29049e];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29050f;
    }
}
