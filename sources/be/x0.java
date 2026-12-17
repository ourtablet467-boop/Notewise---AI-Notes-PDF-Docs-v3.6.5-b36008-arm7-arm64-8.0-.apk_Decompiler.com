package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f3014e;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final y0 a() {
        String str;
        if (this.f3014e == 7 && (str = this.f3010a) != null) {
            return new y0(str, this.f3011b, this.f3012c, this.f3013d);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f3010a == null) {
            sb2.append(" processName");
        }
        if ((this.f3014e & 1) == 0) {
            sb2.append(" pid");
        }
        if ((this.f3014e & 2) == 0) {
            sb2.append(" importance");
        }
        if ((this.f3014e & 4) == 0) {
            sb2.append(" defaultProcess");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }
}
