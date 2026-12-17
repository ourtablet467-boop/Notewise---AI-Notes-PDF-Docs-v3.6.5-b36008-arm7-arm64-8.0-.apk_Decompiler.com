package be;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s0 extends w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f2971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w1 f2972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2973e;

    public s0(String str, String str2, List list, w1 w1Var, int i11) {
        this.f2969a = str;
        this.f2970b = str2;
        this.f2971c = list;
        this.f2972d = w1Var;
        this.f2973e = i11;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0066  */
    public final boolean equals(Object obj) {
        w1 w1Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof w1) {
            s0 s0Var = (s0) ((w1) obj);
            w1 w1Var2 = s0Var.f2972d;
            String str = s0Var.f2970b;
            if (this.f2969a.equals(s0Var.f2969a)) {
                String str2 = this.f2970b;
                if (str2 == null) {
                    if (str == null) {
                        if (this.f2971c.equals(s0Var.f2971c)) {
                            w1Var = this.f2972d;
                            if (w1Var == null) {
                                if (w1Var2 == null) {
                                    if (this.f2973e == s0Var.f2973e) {
                                        return true;
                                    }
                                }
                            } else if (w1Var.equals(w1Var2)) {
                                if (this.f2973e == s0Var.f2973e) {
                                    return true;
                                }
                            }
                        }
                    }
                } else if (str2.equals(str)) {
                    if (this.f2971c.equals(s0Var.f2971c)) {
                        w1Var = this.f2972d;
                        if (w1Var == null) {
                            if (w1Var2 == null) {
                                if (this.f2973e == s0Var.f2973e) {
                                    return true;
                                }
                            }
                        } else if (w1Var.equals(w1Var2)) {
                            if (this.f2973e == s0Var.f2973e) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f2969a.hashCode() ^ 1000003) * 1000003;
        int iHashCode2 = 0;
        String str = this.f2970b;
        int iHashCode3 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f2971c.hashCode()) * 1000003;
        w1 w1Var = this.f2972d;
        if (w1Var != null) {
            iHashCode2 = w1Var.hashCode();
        }
        return ((iHashCode3 ^ iHashCode2) * 1000003) ^ this.f2973e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Exception{type=");
        sb2.append(this.f2969a);
        sb2.append(", reason=");
        sb2.append(this.f2970b);
        sb2.append(", frames=");
        sb2.append(this.f2971c);
        sb2.append(", causedBy=");
        sb2.append(this.f2972d);
        sb2.append(", overflowCount=");
        return a2.b.g(this.f2973e, "}", sb2);
    }
}
