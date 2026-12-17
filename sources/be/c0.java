package be;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f2738g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2739h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f2740i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte f2741j;

    public final d0 a() {
        String str;
        if (this.f2741j == 63 && (str = this.f2733b) != null) {
            return new d0(this.f2732a, str, this.f2734c, this.f2735d, this.f2736e, this.f2737f, this.f2738g, this.f2739h, this.f2740i);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f2741j & 1) == 0) {
            sb2.append(" pid");
        }
        if (this.f2733b == null) {
            sb2.append(" processName");
        }
        if ((this.f2741j & 2) == 0) {
            sb2.append(" reasonCode");
        }
        if ((this.f2741j & 4) == 0) {
            sb2.append(" importance");
        }
        if ((this.f2741j & 8) == 0) {
            sb2.append(" pss");
        }
        if ((this.f2741j & 16) == 0) {
            sb2.append(" rss");
        }
        if ((this.f2741j & 32) == 0) {
            sb2.append(" timestamp");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }
}
