package v2;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o extends n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f42120j;

    public o(j jVar, long j11, long j12, long j13, long j14, List list, long j15, List list2, long j16, long j17) {
        super(jVar, j11, j12, j13, j14, list, j15, j16, j17);
        this.f42120j = list2;
    }

    @Override // v2.n
    public final long d(long j11) {
        return this.f42120j.size();
    }

    @Override // v2.n
    public final j h(k kVar, long j11) {
        return (j) this.f42120j.get((int) (j11 - this.f42114d));
    }

    @Override // v2.n
    public final boolean i() {
        return true;
    }
}
