package a9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t8.i f210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t8.h f211c;

    public b(long j11, t8.i iVar, t8.h hVar) {
        this.f209a = j11;
        this.f210b = iVar;
        this.f211c = hVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f209a == bVar.f209a && this.f210b.equals(bVar.f210b) && this.f211c.equals(bVar.f211c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f209a;
        return ((((((int) ((j11 >>> 32) ^ j11)) ^ 1000003) * 1000003) ^ this.f210b.hashCode()) * 1000003) ^ this.f211c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f209a + ", transportContext=" + this.f210b + ", event=" + this.f211c + "}";
    }
}
