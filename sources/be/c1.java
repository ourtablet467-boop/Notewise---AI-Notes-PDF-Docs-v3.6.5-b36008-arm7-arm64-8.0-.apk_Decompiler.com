package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e1 f2742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f2746e;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final d1 a() {
        e1 e1Var;
        String str;
        String str2;
        if (this.f2746e == 1 && (e1Var = this.f2742a) != null && (str = this.f2743b) != null && (str2 = this.f2744c) != null) {
            return new d1(e1Var, str, str2, this.f2745d);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f2742a == null) {
            sb2.append(" rolloutVariant");
        }
        if (this.f2743b == null) {
            sb2.append(" parameterKey");
        }
        if (this.f2744c == null) {
            sb2.append(" parameterValue");
        }
        if ((1 & this.f2746e) == 0) {
            sb2.append(" templateVersion");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }
}
