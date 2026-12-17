package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2902i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte f2903j;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final n0 a() {
        String str;
        String str2;
        String str3;
        if (this.f2903j == 63 && (str = this.f2895b) != null && (str2 = this.f2901h) != null && (str3 = this.f2902i) != null) {
            return new n0(this.f2894a, str, this.f2896c, this.f2897d, this.f2898e, this.f2899f, this.f2900g, str2, str3);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f2903j & 1) == 0) {
            sb2.append(" arch");
        }
        if (this.f2895b == null) {
            sb2.append(" model");
        }
        if ((this.f2903j & 2) == 0) {
            sb2.append(" cores");
        }
        if ((this.f2903j & 4) == 0) {
            sb2.append(" ram");
        }
        if ((this.f2903j & 8) == 0) {
            sb2.append(" diskSpace");
        }
        if ((this.f2903j & 16) == 0) {
            sb2.append(" simulator");
        }
        if ((this.f2903j & 32) == 0) {
            sb2.append(" state");
        }
        if (this.f2901h == null) {
            sb2.append(" manufacturer");
        }
        if (this.f2902i == null) {
            sb2.append(" modelClass");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }
}
