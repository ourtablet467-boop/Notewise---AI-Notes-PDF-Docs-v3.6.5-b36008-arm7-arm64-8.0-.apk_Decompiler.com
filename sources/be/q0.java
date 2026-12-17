package be;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q0 extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f2948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w1 f2949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o1 f2950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t0 f2951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f2952e;

    public q0(List list, s0 s0Var, o1 o1Var, t0 t0Var, List list2) {
        this.f2948a = list;
        this.f2949b = s0Var;
        this.f2950c = o1Var;
        this.f2951d = t0Var;
        this.f2952e = list2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:27:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    public final boolean equals(Object obj) {
        w1 w1Var;
        o1 o1Var;
        q0 q0Var;
        if (obj != this) {
            if (obj instanceof a2) {
                a2 a2Var = (a2) obj;
                List list = this.f2948a;
                if (list == null) {
                    if (((q0) a2Var).f2948a == null) {
                        w1Var = this.f2949b;
                        if (w1Var == null) {
                            if (((q0) a2Var).f2949b == null) {
                                o1Var = this.f2950c;
                                if (o1Var == null) {
                                    if (((q0) a2Var).f2950c == null) {
                                        q0Var = (q0) a2Var;
                                        if (this.f2951d.equals(q0Var.f2951d) && this.f2952e.equals(q0Var.f2952e)) {
                                        }
                                    }
                                } else if (o1Var.equals(((q0) a2Var).f2950c)) {
                                    q0Var = (q0) a2Var;
                                    if (this.f2951d.equals(q0Var.f2951d)) {
                                    }
                                }
                            }
                        } else if (w1Var.equals(((q0) a2Var).f2949b)) {
                            o1Var = this.f2950c;
                            if (o1Var == null) {
                                if (((q0) a2Var).f2950c == null) {
                                    q0Var = (q0) a2Var;
                                    if (this.f2951d.equals(q0Var.f2951d)) {
                                    }
                                }
                            } else if (o1Var.equals(((q0) a2Var).f2950c)) {
                                q0Var = (q0) a2Var;
                                if (this.f2951d.equals(q0Var.f2951d)) {
                                }
                            }
                        }
                    }
                } else if (list.equals(((q0) a2Var).f2948a)) {
                    w1Var = this.f2949b;
                    if (w1Var == null) {
                        if (((q0) a2Var).f2949b == null) {
                            o1Var = this.f2950c;
                            if (o1Var == null) {
                                if (((q0) a2Var).f2950c == null) {
                                    q0Var = (q0) a2Var;
                                    if (this.f2951d.equals(q0Var.f2951d)) {
                                    }
                                }
                            } else if (o1Var.equals(((q0) a2Var).f2950c)) {
                                q0Var = (q0) a2Var;
                                if (this.f2951d.equals(q0Var.f2951d)) {
                                }
                            }
                        }
                    } else if (w1Var.equals(((q0) a2Var).f2949b)) {
                        o1Var = this.f2950c;
                        if (o1Var == null) {
                            if (((q0) a2Var).f2950c == null) {
                                q0Var = (q0) a2Var;
                                if (this.f2951d.equals(q0Var.f2951d)) {
                                }
                            }
                        } else if (o1Var.equals(((q0) a2Var).f2950c)) {
                            q0Var = (q0) a2Var;
                            if (this.f2951d.equals(q0Var.f2951d)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        List list = this.f2948a;
        int iHashCode2 = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        w1 w1Var = this.f2949b;
        int iHashCode3 = (iHashCode2 ^ (w1Var == null ? 0 : w1Var.hashCode())) * 1000003;
        o1 o1Var = this.f2950c;
        if (o1Var != null) {
            iHashCode = o1Var.hashCode();
        }
        return ((((iHashCode ^ iHashCode3) * 1000003) ^ this.f2951d.hashCode()) * 1000003) ^ this.f2952e.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.f2948a + ", exception=" + this.f2949b + ", appExitInfo=" + this.f2950c + ", signal=" + this.f2951d + ", binaries=" + this.f2952e + "}";
    }
}
