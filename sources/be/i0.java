package be;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f2822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t1 f2824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k2 f2825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j2 f2826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u1 f2827j;
    public List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2828l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte f2829m;

    public final j0 a() {
        String str;
        String str2;
        t1 t1Var;
        if (this.f2829m == 7 && (str = this.f2818a) != null && (str2 = this.f2819b) != null && (t1Var = this.f2824g) != null) {
            return new j0(str, str2, this.f2820c, this.f2821d, this.f2822e, this.f2823f, t1Var, this.f2825h, this.f2826i, this.f2827j, this.k, this.f2828l);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f2818a == null) {
            sb2.append(" generator");
        }
        if (this.f2819b == null) {
            sb2.append(" identifier");
        }
        if ((this.f2829m & 1) == 0) {
            sb2.append(" startedAt");
        }
        if ((this.f2829m & 2) == 0) {
            sb2.append(" crashed");
        }
        if (this.f2824g == null) {
            sb2.append(" app");
        }
        if ((this.f2829m & 4) == 0) {
            sb2.append(" generatorType");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }
}
