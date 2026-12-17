package ia;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k extends h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f23249f = new k(new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f23250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f23251e;

    public k(Object[] objArr, int i11) {
        this.f23250d = objArr;
        this.f23251e = i11;
    }

    @Override // ia.h, ia.e
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f23250d;
        int i11 = this.f23251e;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // ia.e
    public final int b() {
        return this.f23251e;
    }

    @Override // ia.e
    public final int c() {
        return 0;
    }

    @Override // ia.e
    public final Object[] d() {
        return this.f23250d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        a.d(i11, this.f23251e);
        Object obj = this.f23250d[i11];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f23251e;
    }
}
