package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t0 extends x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2983c;

    public t0(String str, String str2, long j11) {
        this.f2981a = str;
        this.f2982b = str2;
        this.f2983c = j11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x1) {
            t0 t0Var = (t0) ((x1) obj);
            if (this.f2981a.equals(t0Var.f2981a) && this.f2982b.equals(t0Var.f2982b) && this.f2983c == t0Var.f2983c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.f2981a.hashCode() ^ 1000003) * 1000003) ^ this.f2982b.hashCode()) * 1000003;
        long j11 = this.f2983c;
        return iHashCode ^ ((int) ((j11 >>> 32) ^ j11));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Signal{name=");
        sb2.append(this.f2981a);
        sb2.append(", code=");
        sb2.append(this.f2982b);
        sb2.append(", address=");
        return a2.b.j(sb2, this.f2983c, "}");
    }
}
