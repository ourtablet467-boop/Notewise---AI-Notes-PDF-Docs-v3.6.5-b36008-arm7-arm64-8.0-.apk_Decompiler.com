package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d1 extends g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f2 f2768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2771d;

    public d1(e1 e1Var, String str, String str2, long j11) {
        this.f2768a = e1Var;
        this.f2769b = str;
        this.f2770c = str2;
        this.f2771d = j11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g2) {
            d1 d1Var = (d1) ((g2) obj);
            if (this.f2768a.equals(d1Var.f2768a) && this.f2769b.equals(d1Var.f2769b) && this.f2770c.equals(d1Var.f2770c) && this.f2771d == d1Var.f2771d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((this.f2768a.hashCode() ^ 1000003) * 1000003) ^ this.f2769b.hashCode()) * 1000003) ^ this.f2770c.hashCode()) * 1000003;
        long j11 = this.f2771d;
        return iHashCode ^ ((int) ((j11 >>> 32) ^ j11));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutVariant=");
        sb2.append(this.f2768a);
        sb2.append(", parameterKey=");
        sb2.append(this.f2769b);
        sb2.append(", parameterValue=");
        sb2.append(this.f2770c);
        sb2.append(", templateVersion=");
        return a2.b.j(sb2, this.f2771d, "}");
    }
}
