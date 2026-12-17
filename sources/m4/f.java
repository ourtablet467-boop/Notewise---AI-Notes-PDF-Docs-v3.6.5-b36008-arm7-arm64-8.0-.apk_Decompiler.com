package m4;

import android.text.Layout;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f28423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f28425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f28427e;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f28433l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Layout.Alignment f28436o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Layout.Alignment f28437p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f28439r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f28441t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f28442u;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28428f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28429g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f28430h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f28431i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f28432j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f28434m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f28435n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f28438q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f28440s = Float.MAX_VALUE;

    public final void a(f fVar) {
        int i11;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (fVar != null) {
            if (!this.f28425c && fVar.f28425c) {
                this.f28424b = fVar.f28424b;
                this.f28425c = true;
            }
            if (this.f28430h == -1) {
                this.f28430h = fVar.f28430h;
            }
            if (this.f28431i == -1) {
                this.f28431i = fVar.f28431i;
            }
            if (this.f28423a == null && (str = fVar.f28423a) != null) {
                this.f28423a = str;
            }
            if (this.f28428f == -1) {
                this.f28428f = fVar.f28428f;
            }
            if (this.f28429g == -1) {
                this.f28429g = fVar.f28429g;
            }
            if (this.f28435n == -1) {
                this.f28435n = fVar.f28435n;
            }
            if (this.f28436o == null && (alignment2 = fVar.f28436o) != null) {
                this.f28436o = alignment2;
            }
            if (this.f28437p == null && (alignment = fVar.f28437p) != null) {
                this.f28437p = alignment;
            }
            if (this.f28438q == -1) {
                this.f28438q = fVar.f28438q;
            }
            if (this.f28432j == -1) {
                this.f28432j = fVar.f28432j;
                this.k = fVar.k;
            }
            if (this.f28439r == null) {
                this.f28439r = fVar.f28439r;
            }
            if (this.f28440s == Float.MAX_VALUE) {
                this.f28440s = fVar.f28440s;
            }
            if (this.f28441t == null) {
                this.f28441t = fVar.f28441t;
            }
            if (this.f28442u == null) {
                this.f28442u = fVar.f28442u;
            }
            if (!this.f28427e && fVar.f28427e) {
                this.f28426d = fVar.f28426d;
                this.f28427e = true;
            }
            if (this.f28434m == -1 && (i11 = fVar.f28434m) != -1) {
                this.f28434m = i11;
            }
        }
    }
}
