package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j1 extends n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k1 f2854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m1 f2855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l1 f2856c;

    public j1(k1 k1Var, m1 m1Var, l1 l1Var) {
        this.f2854a = k1Var;
        this.f2855b = m1Var;
        this.f2856c = l1Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n2) {
            j1 j1Var = (j1) ((n2) obj);
            if (this.f2854a.equals(j1Var.f2854a) && this.f2855b.equals(j1Var.f2855b) && this.f2856c.equals(j1Var.f2856c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f2854a.hashCode() ^ 1000003) * 1000003) ^ this.f2855b.hashCode()) * 1000003) ^ this.f2856c.hashCode();
    }

    public final String toString() {
        return "StaticSessionData{appData=" + this.f2854a + ", osData=" + this.f2855b + ", deviceData=" + this.f2856c + "}";
    }
}
