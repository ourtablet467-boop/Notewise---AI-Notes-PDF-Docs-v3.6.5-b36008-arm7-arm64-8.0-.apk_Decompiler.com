package lf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f27677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f27679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f27680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f27681e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f27682f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f27683g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f27684h;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final b a() {
        if (this.f27684h == 3 && this.f27678b != 0) {
            return new b(this.f27677a, this.f27678b, this.f27679c, this.f27680d, this.f27681e, this.f27682f, this.f27683g);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f27678b == 0) {
            sb2.append(" registrationStatus");
        }
        if ((this.f27684h & 1) == 0) {
            sb2.append(" expiresInSecs");
        }
        if ((this.f27684h & 2) == 0) {
            sb2.append(" tokenCreationEpochInSecs");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }
}
