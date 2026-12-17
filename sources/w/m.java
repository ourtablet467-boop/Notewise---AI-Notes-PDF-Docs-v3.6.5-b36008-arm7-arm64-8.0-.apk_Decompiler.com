package w;

import p40.x;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m extends x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f43711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f43712c;

    public m(l lVar) {
        this.f43712c = lVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f43711b < this.f43712c.f();
    }

    @Override // p40.x
    public final int nextInt() {
        int i11 = this.f43711b;
        this.f43711b = i11 + 1;
        return this.f43712c.d(i11);
    }
}
