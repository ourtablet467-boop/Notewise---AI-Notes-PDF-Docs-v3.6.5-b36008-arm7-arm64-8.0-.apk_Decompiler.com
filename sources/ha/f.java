package ha;

import java.util.Objects;
import la.aa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f22162f = new f(new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f22163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f22164e;

    public f(Object[] objArr, int i11) {
        this.f22163d = objArr;
        this.f22164e = i11;
    }

    @Override // ha.a
    public final Object[] a() {
        return this.f22163d;
    }

    @Override // ha.a
    public final int b() {
        return 0;
    }

    @Override // ha.a
    public final int c() {
        return this.f22164e;
    }

    @Override // ha.e, ha.a
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.f22163d;
        int i11 = this.f22164e;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        aa.a(i11, this.f22164e);
        Object obj = this.f22163d[i11];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22164e;
    }
}
