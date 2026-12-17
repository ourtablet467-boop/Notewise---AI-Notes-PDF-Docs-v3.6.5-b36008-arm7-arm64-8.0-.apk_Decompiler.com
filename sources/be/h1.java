package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h1 extends j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2807d;

    public h1(String str, int i11, String str2, boolean z5) {
        this.f2804a = i11;
        this.f2805b = str;
        this.f2806c = str2;
        this.f2807d = z5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j2) {
            h1 h1Var = (h1) ((j2) obj);
            if (this.f2804a == h1Var.f2804a && this.f2805b.equals(h1Var.f2805b) && this.f2806c.equals(h1Var.f2806c) && this.f2807d == h1Var.f2807d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f2804a ^ 1000003) * 1000003) ^ this.f2805b.hashCode()) * 1000003) ^ this.f2806c.hashCode()) * 1000003) ^ (this.f2807d ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OperatingSystem{platform=");
        sb2.append(this.f2804a);
        sb2.append(", version=");
        sb2.append(this.f2805b);
        sb2.append(", buildVersion=");
        sb2.append(this.f2806c);
        sb2.append(", jailbroken=");
        return df.f.n(sb2, this.f2807d, "}");
    }
}
