package cp;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f15600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15601b;

    public c(long j11, long j12) {
        this.f15600a = j11;
        this.f15601b = j12;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f15600a == cVar.f15600a && this.f15601b == cVar.f15601b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f15600a;
        int i11 = (((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003;
        long j12 = this.f15601b;
        return i11 ^ ((int) ((j12 >>> 32) ^ j12));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NoteThumbnailGlideSignature{lastUpdatedTimestamp=");
        sb2.append(this.f15600a);
        sb2.append(", lastSyncTimestamp=");
        return a2.b.j(sb2, this.f15601b, "}");
    }
}
