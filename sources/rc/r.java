package rc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f38023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f38024b;

    public r(int i11, long j11) {
        this.f38023a = i11;
        this.f38024b = j11;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof r) {
                r rVar = (r) obj;
                if (this.f38023a == rVar.f38023a && this.f38024b == rVar.f38024b) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j11 = this.f38024b;
        return ((int) ((j11 >>> 32) ^ j11)) ^ ((this.f38023a ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventRecord{eventType=");
        sb2.append(this.f38023a);
        sb2.append(", eventTimestamp=");
        return a2.b.j(sb2, this.f38024b, "}");
    }
}
