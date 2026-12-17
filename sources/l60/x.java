package l60;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class x extends p40.d implements RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k[] f27241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f27242c;

    public x(k[] kVarArr, int[] iArr) {
        this.f27241b = kVarArr;
        this.f27242c = iArr;
    }

    @Override // p40.a
    public final int a() {
        return this.f27241b.length;
    }

    @Override // p40.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof k) {
            return super.contains((k) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        return this.f27241b[i11];
    }

    @Override // p40.d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof k) {
            return super.indexOf((k) obj);
        }
        return -1;
    }

    @Override // p40.d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof k) {
            return super.lastIndexOf((k) obj);
        }
        return -1;
    }
}
