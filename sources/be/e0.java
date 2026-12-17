package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2777c;

    public e0(String str, String str2, String str3) {
        this.f2775a = str;
        this.f2776b = str2;
        this.f2777c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n1) {
            e0 e0Var = (e0) ((n1) obj);
            if (this.f2775a.equals(e0Var.f2775a) && this.f2776b.equals(e0Var.f2776b) && this.f2777c.equals(e0Var.f2777c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f2775a.hashCode() ^ 1000003) * 1000003) ^ this.f2776b.hashCode()) * 1000003) ^ this.f2777c.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BuildIdMappingForArch{arch=");
        sb2.append(this.f2775a);
        sb2.append(", libraryName=");
        sb2.append(this.f2776b);
        sb2.append(", buildId=");
        return a2.b.k(sb2, this.f2777c, "}");
    }
}
