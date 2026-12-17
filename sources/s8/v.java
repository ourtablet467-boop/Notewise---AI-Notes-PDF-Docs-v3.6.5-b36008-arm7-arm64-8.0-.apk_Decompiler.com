package s8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class v extends i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f39156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f39157b;

    public v(h0 h0Var, g0 g0Var) {
        this.f39156a = h0Var;
        this.f39157b = g0Var;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    public final boolean equals(Object obj) {
        g0 g0Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof i0) {
            i0 i0Var = (i0) obj;
            h0 h0Var = this.f39156a;
            if (h0Var == null) {
                if (((v) i0Var).f39156a == null) {
                    g0Var = this.f39157b;
                    if (g0Var == null) {
                        if (((v) i0Var).f39157b == null) {
                            return true;
                        }
                    } else if (g0Var.equals(((v) i0Var).f39157b)) {
                        return true;
                    }
                }
            } else if (h0Var.equals(((v) i0Var).f39156a)) {
                g0Var = this.f39157b;
                if (g0Var == null) {
                    if (((v) i0Var).f39157b == null) {
                        return true;
                    }
                } else if (g0Var.equals(((v) i0Var).f39157b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        h0 h0Var = this.f39156a;
        int iHashCode2 = ((h0Var == null ? 0 : h0Var.hashCode()) ^ 1000003) * 1000003;
        g0 g0Var = this.f39157b;
        if (g0Var != null) {
            iHashCode = g0Var.hashCode();
        }
        return iHashCode ^ iHashCode2;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f39156a + ", mobileSubtype=" + this.f39157b + "}";
    }
}
