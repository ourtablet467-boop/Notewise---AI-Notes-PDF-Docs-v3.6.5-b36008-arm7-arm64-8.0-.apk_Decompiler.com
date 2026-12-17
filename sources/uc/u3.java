package uc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u3 extends v3 implements tc.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u3 f41331d = new u3(p0.f41280d, p0.f41279c);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q0 f41332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f41333c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public u3(q0 q0Var, q0 q0Var2) {
        q0Var.getClass();
        this.f41332b = q0Var;
        q0Var2.getClass();
        this.f41333c = q0Var2;
        if (q0Var.a(q0Var2) > 0 || q0Var == p0.f41279c || q0Var2 == p0.f41280d) {
            StringBuilder sb2 = new StringBuilder("Invalid range: ");
            StringBuilder sb3 = new StringBuilder(16);
            q0Var.b(sb3);
            sb3.append("..");
            q0Var2.c(sb3);
            sb2.append(sb3.toString());
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    @Override // tc.p
    public final boolean apply(Object obj) {
        ((Comparable) obj).getClass();
        return this.f41332b.d() && !this.f41333c.d();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u3) {
            u3 u3Var = (u3) obj;
            if (this.f41332b.equals(u3Var.f41332b) && this.f41333c.equals(u3Var.f41333c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f41333c.hashCode() + (this.f41332b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(16);
        this.f41332b.b(sb2);
        sb2.append("..");
        this.f41333c.c(sb2);
        return sb2.toString();
    }
}
