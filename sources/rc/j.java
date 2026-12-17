package rc;

import java.util.Objects;
import na.hg;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f38013e = new j(new Object[0]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f38014d;

    public j(Object[] objArr) {
        this.f38014d = objArr;
    }

    @Override // rc.h, rc.e
    public final int a(Object[] objArr) {
        System.arraycopy(this.f38014d, 0, objArr, 0, 0);
        return 0;
    }

    @Override // rc.e
    public final int b() {
        return 0;
    }

    @Override // rc.e
    public final int c() {
        return 0;
    }

    @Override // rc.e
    public final Object[] d() {
        return this.f38014d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        hg.a(i11, 0);
        Object obj = this.f38014d[i11];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 0;
    }
}
