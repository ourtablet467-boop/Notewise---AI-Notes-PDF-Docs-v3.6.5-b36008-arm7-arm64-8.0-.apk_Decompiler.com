package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a1 extends d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Double f2701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f2705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f2706f;

    public a1(Double d11, int i11, boolean z5, int i12, long j11, long j12) {
        this.f2701a = d11;
        this.f2702b = i11;
        this.f2703c = z5;
        this.f2704d = i12;
        this.f2705e = j11;
        this.f2706f = j12;
    }

    public final boolean equals(Object obj) {
        a1 a1Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d2) {
            d2 d2Var = (d2) obj;
            Double d11 = this.f2701a;
            if (d11 == null) {
                if (((a1) d2Var).f2701a == null) {
                    a1Var = (a1) d2Var;
                    if (this.f2702b == a1Var.f2702b && this.f2703c == a1Var.f2703c && this.f2704d == a1Var.f2704d && this.f2705e == a1Var.f2705e && this.f2706f == a1Var.f2706f) {
                        return true;
                    }
                }
            } else if (d11.equals(((a1) d2Var).f2701a)) {
                a1Var = (a1) d2Var;
                if (this.f2702b == a1Var.f2702b) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Double d11 = this.f2701a;
        int iHashCode = ((((((((d11 == null ? 0 : d11.hashCode()) ^ 1000003) * 1000003) ^ this.f2702b) * 1000003) ^ (this.f2703c ? 1231 : 1237)) * 1000003) ^ this.f2704d) * 1000003;
        long j11 = this.f2705e;
        long j12 = this.f2706f;
        return ((iHashCode ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ ((int) (j12 ^ (j12 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Device{batteryLevel=");
        sb2.append(this.f2701a);
        sb2.append(", batteryVelocity=");
        sb2.append(this.f2702b);
        sb2.append(", proximityOn=");
        sb2.append(this.f2703c);
        sb2.append(", orientation=");
        sb2.append(this.f2704d);
        sb2.append(", ramUsed=");
        sb2.append(this.f2705e);
        sb2.append(", diskUsed=");
        return a2.b.j(sb2, this.f2706f, "}");
    }
}
