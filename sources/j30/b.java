package j30;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l30.a f24683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h30.a f24685c;

    public b(l30.a aVar, long j11, h30.a aVar2) {
        if (aVar == null) {
            throw new NullPointerException("Null resource");
        }
        this.f24683a = aVar;
        this.f24684b = j11;
        if (aVar2 == null) {
            throw new NullPointerException("Null exemplarFilter");
        }
        this.f24685c = aVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        Object obj2 = u20.c.f40811a;
        return obj2.equals(obj2) && this.f24683a.equals(bVar.f24683a) && this.f24684b == bVar.f24684b && this.f24685c.equals(bVar.f24685c);
    }

    public final int hashCode() {
        int iHashCode = (((u20.c.f40811a.hashCode() ^ 1000003) * 1000003) ^ this.f24683a.hashCode()) * 1000003;
        long j11 = this.f24684b;
        return ((iHashCode ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f24685c.hashCode();
    }

    public final String toString() {
        return "MeterProviderSharedState{clock=" + u20.c.f40811a + ", resource=" + this.f24683a + ", startEpochNanos=" + this.f24684b + ", exemplarFilter=" + this.f24685c + "}";
    }
}
