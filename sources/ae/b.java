package ae;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f309f;

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    public b(String str, String str2, String str3, String str4, long j11) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.f305b = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.f306c = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.f307d = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.f308e = str4;
        this.f309f = j11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            b bVar = (b) ((o) obj);
            if (this.f305b.equals(bVar.f305b) && this.f306c.equals(bVar.f306c) && this.f307d.equals(bVar.f307d) && this.f308e.equals(bVar.f308e) && this.f309f == bVar.f309f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f305b.hashCode() ^ 1000003) * 1000003) ^ this.f306c.hashCode()) * 1000003) ^ this.f307d.hashCode()) * 1000003) ^ this.f308e.hashCode()) * 1000003;
        long j11 = this.f309f;
        return iHashCode ^ ((int) ((j11 >>> 32) ^ j11));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutId=");
        sb2.append(this.f305b);
        sb2.append(", parameterKey=");
        sb2.append(this.f306c);
        sb2.append(", parameterValue=");
        sb2.append(this.f307d);
        sb2.append(", variantId=");
        sb2.append(this.f308e);
        sb2.append(", templateVersion=");
        return a2.b.j(sb2, this.f309f, "}");
    }
}
