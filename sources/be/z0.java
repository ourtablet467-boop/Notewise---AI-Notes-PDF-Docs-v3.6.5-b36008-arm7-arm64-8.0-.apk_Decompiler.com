package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Double f3026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f3030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f3031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f3032g;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final a1 a() {
        if (this.f3032g == 31) {
            return new a1(this.f3026a, this.f3027b, this.f3028c, this.f3029d, this.f3030e, this.f3031f);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f3032g & 1) == 0) {
            sb2.append(" batteryVelocity");
        }
        if ((this.f3032g & 2) == 0) {
            sb2.append(" proximityOn");
        }
        if ((this.f3032g & 4) == 0) {
            sb2.append(" orientation");
        }
        if ((this.f3032g & 8) == 0) {
            sb2.append(" ramUsed");
        }
        if ((this.f3032g & 16) == 0) {
            sb2.append(" diskUsed");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }
}
