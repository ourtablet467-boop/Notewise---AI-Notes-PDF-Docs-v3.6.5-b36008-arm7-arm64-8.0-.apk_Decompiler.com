package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e1 extends f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2779b;

    public e1(String str, String str2) {
        this.f2778a = str;
        this.f2779b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f2) {
            e1 e1Var = (e1) ((f2) obj);
            if (this.f2778a.equals(e1Var.f2778a) && this.f2779b.equals(e1Var.f2779b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f2778a.hashCode() ^ 1000003) * 1000003) ^ this.f2779b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutVariant{rolloutId=");
        sb2.append(this.f2778a);
        sb2.append(", variantId=");
        return a2.b.k(sb2, this.f2779b, "}");
    }
}
