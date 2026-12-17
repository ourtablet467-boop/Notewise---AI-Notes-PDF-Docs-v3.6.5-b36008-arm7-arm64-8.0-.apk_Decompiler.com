package kf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f26245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f26246c;

    public a(long j11, long j12, String str) {
        this.f26244a = str;
        this.f26245b = j11;
        this.f26246c = j12;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f26244a.equals(aVar.f26244a) && this.f26245b == aVar.f26245b && this.f26246c == aVar.f26246c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f26244a.hashCode() ^ 1000003) * 1000003;
        long j11 = this.f26245b;
        long j12 = this.f26246c;
        return ((iHashCode ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ ((int) (j12 ^ (j12 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallationTokenResult{token=");
        sb2.append(this.f26244a);
        sb2.append(", tokenExpirationTimestamp=");
        sb2.append(this.f26245b);
        sb2.append(", tokenCreationTimestamp=");
        return a2.b.j(sb2, this.f26246c, "}");
    }
}
