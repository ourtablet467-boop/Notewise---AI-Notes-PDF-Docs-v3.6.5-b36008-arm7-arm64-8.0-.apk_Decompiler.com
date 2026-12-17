package s8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f39135a;

    public o(r rVar) {
        z zVar = z.f39160b;
        this.f39135a = rVar;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof a0) {
                if (this.f39135a.equals(((o) ((a0) obj)).f39135a)) {
                    Object obj2 = z.f39160b;
                    if (obj2.equals(obj2)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.f39135a.hashCode() ^ 1000003) * 1000003) ^ z.f39160b.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.f39135a + ", productIdOrigin=" + z.f39160b + "}";
    }
}
