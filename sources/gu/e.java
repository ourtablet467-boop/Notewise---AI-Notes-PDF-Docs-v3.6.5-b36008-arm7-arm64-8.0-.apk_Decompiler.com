package gu;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends k2.a implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f20778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f20779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f20780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f20781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f20782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f20783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f20784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f20785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f20786j;
    public final float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f20787l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f20788m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f20789n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f20790o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f20791p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f20792q;

    public e(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, float f26) {
        this.f20778b = f10;
        this.f20779c = f11;
        this.f20780d = f12;
        this.f20781e = f13;
        this.f20782f = f14;
        this.f20783g = f15;
        this.f20784h = f16;
        this.f20785i = f17;
        this.f20786j = f18;
        this.k = f19;
        this.f20787l = f21;
        this.f20788m = f22;
        this.f20789n = f23;
        this.f20790o = f24;
        this.f20791p = f25;
        this.f20792q = f26;
    }

    @Override // gu.g
    public final float A() {
        return Math.max(this.f20782f, this.f20783g);
    }

    @Override // gu.b
    public final float B() {
        return this.f20791p;
    }

    @Override // gu.g
    public final float F() {
        return Math.max(this.f20784h, this.f20785i);
    }

    @Override // gu.g
    public final float G() {
        return this.f20781e;
    }

    @Override // gu.g
    public final float b() {
        return this.f20778b;
    }

    @Override // gu.b
    public final float d() {
        return this.f20787l;
    }

    @Override // gu.b
    public final float e() {
        return this.f20786j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f20778b == eVar.f20778b && this.f20779c == eVar.f20779c && this.f20780d == eVar.f20780d && this.f20781e == eVar.f20781e && this.f20782f == eVar.f20782f && this.f20783g == eVar.f20783g && this.f20784h == eVar.f20784h && this.f20785i == eVar.f20785i && this.f20786j == eVar.f20786j && this.k == eVar.k && this.f20787l == eVar.f20787l && this.f20788m == eVar.f20788m && this.f20789n == eVar.f20789n && this.f20790o == eVar.f20790o && this.f20791p == eVar.f20791p && this.f20792q == eVar.f20792q) {
                return true;
            }
        }
        return false;
    }

    @Override // gu.b
    public final float f() {
        return this.f20784h;
    }

    @Override // gu.b
    public final float g() {
        return this.f20790o;
    }

    public final int hashCode() {
        return Float.hashCode(this.f20792q) + a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(Float.hashCode(this.f20778b) * 31, this.f20779c, 31), this.f20780d, 31), this.f20781e, 31), this.f20782f, 31), this.f20783g, 31), this.f20784h, 31), this.f20785i, 31), this.f20786j, 31), this.k, 31), this.f20787l, 31), this.f20788m, 31), this.f20789n, 31), this.f20790o, 31), this.f20791p, 31);
    }

    @Override // gu.g
    public final float j() {
        return this.f20779c;
    }

    @Override // gu.b
    public final float n() {
        return this.k;
    }

    @Override // gu.b
    public final float o() {
        return this.f20785i;
    }

    @Override // gu.g
    public final float q() {
        return this.f20780d;
    }

    @Override // gu.b
    public final float r() {
        return this.f20789n;
    }

    @Override // gu.b
    public final float s() {
        return this.f20782f;
    }

    @Override // gu.b
    public final float t() {
        return this.f20792q;
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f20778b), Float.valueOf(this.f20779c), Float.valueOf(this.f20780d), Float.valueOf(this.f20781e), Float.valueOf(this.f20782f), Float.valueOf(this.f20783g), Float.valueOf(this.f20784h), Float.valueOf(this.f20785i), Float.valueOf(this.f20786j), Float.valueOf(this.k), Float.valueOf(this.f20787l), Float.valueOf(this.f20788m), Float.valueOf(this.f20789n), Float.valueOf(this.f20790o), Float.valueOf(this.f20791p), Float.valueOf(this.f20792q)};
        String[] strArrSplit = "b;c;d;e;f;g;h;i;j;k;l;m;n;o;p;q".length() == 0 ? new String[0] : "b;c;d;e;f;g;h;i;j;k;l;m;n;o;p;q".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(e.class, sb2, "[");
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
        return this.f20788m;
    }

    @Override // gu.b
    public final float z() {
        return this.f20783g;
    }
}
