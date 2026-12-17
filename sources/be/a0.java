package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f2692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f2693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f2694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f2695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2696h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2697i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public l2 f2698j;
    public r1 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public o1 f2699l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte f2700m;

    public final b0 a() {
        if (this.f2700m == 1 && this.f2689a != null && this.f2690b != null && this.f2692d != null && this.f2696h != null && this.f2697i != null) {
            return new b0(this.f2689a, this.f2690b, this.f2691c, this.f2692d, this.f2693e, this.f2694f, this.f2695g, this.f2696h, this.f2697i, this.f2698j, this.k, this.f2699l);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f2689a == null) {
            sb2.append(" sdkVersion");
        }
        if (this.f2690b == null) {
            sb2.append(" gmpAppId");
        }
        if ((1 & this.f2700m) == 0) {
            sb2.append(" platform");
        }
        if (this.f2692d == null) {
            sb2.append(" installationUuid");
        }
        if (this.f2696h == null) {
            sb2.append(" buildVersion");
        }
        if (this.f2697i == null) {
            sb2.append(" displayVersion");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }
}
