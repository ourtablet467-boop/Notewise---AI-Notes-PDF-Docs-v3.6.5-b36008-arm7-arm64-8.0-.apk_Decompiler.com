package jg;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f25118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f25119f;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final c a() {
        if (this.f25119f == 1 && this.f25114a != null && this.f25115b != null && this.f25116c != null && this.f25117d != null) {
            return new c(this.f25114a, this.f25115b, this.f25116c, this.f25117d, this.f25118e);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f25114a == null) {
            sb2.append(" rolloutId");
        }
        if (this.f25115b == null) {
            sb2.append(" variantId");
        }
        if (this.f25116c == null) {
            sb2.append(" parameterKey");
        }
        if (this.f25117d == null) {
            sb2.append(" parameterValue");
        }
        if ((1 & this.f25119f) == 0) {
            sb2.append(" templateVersion");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }
}
