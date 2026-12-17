package pa;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f34608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f34609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f34610f = 1;

    public a0(Object[] objArr, int i11) {
        this.f34608d = objArr;
        this.f34609e = i11;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        na.ve.a(i11, this.f34610f);
        Object obj = this.f34608d[i11 + i11 + this.f34609e];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f34610f;
    }
}
