package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f2999f;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final w0 a() {
        String str;
        if (this.f2999f == 7 && (str = this.f2995b) != null) {
            return new w0(this.f2994a, str, this.f2996c, this.f2997d, this.f2998e);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f2999f & 1) == 0) {
            sb2.append(" pc");
        }
        if (this.f2995b == null) {
            sb2.append(" symbol");
        }
        if ((this.f2999f & 2) == 0) {
            sb2.append(" offset");
        }
        if ((this.f2999f & 4) == 0) {
            sb2.append(" importance");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }
}
