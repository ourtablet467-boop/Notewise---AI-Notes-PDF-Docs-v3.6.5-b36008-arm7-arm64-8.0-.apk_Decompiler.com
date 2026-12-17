package ka;

import java.util.Objects;
import na.y0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f26208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f26209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f26210f;

    public k(int i11, int i12, Object[] objArr) {
        this.f26208d = objArr;
        this.f26209e = i11;
        this.f26210f = i12;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        y0.a(i11, this.f26210f);
        Object obj = this.f26208d[i11 + i11 + this.f26209e];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26210f;
    }
}
