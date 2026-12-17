package na;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends ii {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f30140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f30141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f30142f = 1;

    public f(Object[] objArr, int i11) {
        this.f30140d = objArr;
        this.f30141e = i11;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        lc.a(i11, this.f30142f);
        Object obj = this.f30140d[i11 + i11 + this.f30141e];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f30142f;
    }
}
