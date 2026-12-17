package gu;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends k2.a implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f20762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f20763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f20764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f20765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f20766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f20767g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f20768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f20769i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f20770j;
    public final float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f20771l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f20772m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f20773n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f20774o;

    public c(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24) {
        this.f20762b = f10;
        this.f20763c = f11;
        this.f20764d = f12;
        this.f20765e = f13;
        this.f20766f = f14;
        this.f20767g = f15;
        this.f20768h = f16;
        this.f20769i = f17;
        this.f20770j = f18;
        this.k = f19;
        this.f20771l = f21;
        this.f20772m = f22;
        this.f20773n = f23;
        this.f20774o = f24;
    }

    @Override // gu.g
    public final float A() {
        return this.f20764d;
    }

    @Override // gu.b
    public final float B() {
        return this.f20773n;
    }

    @Override // gu.g
    public final float F() {
        return this.f20767g;
    }

    @Override // gu.g
    public final float G() {
        return this.f20766f;
    }

    @Override // gu.g
    public final float b() {
        return this.f20762b;
    }

    @Override // gu.b
    public final float d() {
        return this.f20770j;
    }

    @Override // gu.b
    public final float e() {
        return this.f20768h;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f20762b == cVar.f20762b && this.f20763c == cVar.f20763c && this.f20764d == cVar.f20764d && this.f20765e == cVar.f20765e && this.f20766f == cVar.f20766f && this.f20767g == cVar.f20767g && this.f20768h == cVar.f20768h && this.f20769i == cVar.f20769i && this.f20770j == cVar.f20770j && this.k == cVar.k && this.f20771l == cVar.f20771l && this.f20772m == cVar.f20772m && this.f20773n == cVar.f20773n && this.f20774o == cVar.f20774o) {
                return true;
            }
        }
        return false;
    }

    @Override // gu.b
    public final float g() {
        return this.f20772m;
    }

    public final int hashCode() {
        return Float.hashCode(this.f20774o) + a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(Float.hashCode(this.f20762b) * 31, this.f20763c, 31), this.f20764d, 31), this.f20765e, 31), this.f20766f, 31), this.f20767g, 31), this.f20768h, 31), this.f20769i, 31), this.f20770j, 31), this.k, 31), this.f20771l, 31), this.f20772m, 31), this.f20773n, 31);
    }

    @Override // gu.g
    public final float j() {
        return this.f20763c;
    }

    @Override // gu.b
    public final float n() {
        return this.f20769i;
    }

    @Override // gu.g
    public final float q() {
        return this.f20765e;
    }

    @Override // gu.b
    public final float r() {
        return this.f20771l;
    }

    @Override // gu.b
    public final float t() {
        return this.f20774o;
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f20762b), Float.valueOf(this.f20763c), Float.valueOf(this.f20764d), Float.valueOf(this.f20765e), Float.valueOf(this.f20766f), Float.valueOf(this.f20767g), Float.valueOf(this.f20768h), Float.valueOf(this.f20769i), Float.valueOf(this.f20770j), Float.valueOf(this.k), Float.valueOf(this.f20771l), Float.valueOf(this.f20772m), Float.valueOf(this.f20773n), Float.valueOf(this.f20774o)};
        String[] strArrSplit = "b;c;d;e;f;g;h;i;j;k;l;m;n;o".length() == 0 ? new String[0] : "b;c;d;e;f;g;h;i;j;k;l;m;n;o".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(c.class, sb2, "[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // gu.b
    public final float v() {
        return this.k;
    }
}
