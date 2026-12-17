package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final vd.e f2876f;

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    public k1(String str, String str2, String str3, String str4, int i11, vd.e eVar) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.f2871a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.f2872b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.f2873c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.f2874d = str4;
        this.f2875e = i11;
        this.f2876f = eVar;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof k1) {
                k1 k1Var = (k1) obj;
                if (this.f2871a.equals(k1Var.f2871a) && this.f2872b.equals(k1Var.f2872b) && this.f2873c.equals(k1Var.f2873c) && this.f2874d.equals(k1Var.f2874d) && this.f2875e == k1Var.f2875e && this.f2876f.equals(k1Var.f2876f)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((((((((this.f2871a.hashCode() ^ 1000003) * 1000003) ^ this.f2872b.hashCode()) * 1000003) ^ this.f2873c.hashCode()) * 1000003) ^ this.f2874d.hashCode()) * 1000003) ^ this.f2875e) * 1000003) ^ this.f2876f.hashCode();
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.f2871a + ", versionCode=" + this.f2872b + ", versionName=" + this.f2873c + ", installUuid=" + this.f2874d + ", deliveryMechanism=" + this.f2875e + ", developmentPlatformProvider=" + this.f2876f + "}";
    }
}
