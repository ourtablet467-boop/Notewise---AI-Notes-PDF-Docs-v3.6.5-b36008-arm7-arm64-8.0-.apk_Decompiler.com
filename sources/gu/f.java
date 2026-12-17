package gu;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends k2.a implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f20793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f20794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f20795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f20796e;

    public f(float f10, float f11, float f12, float f13) {
        this.f20793b = f10;
        this.f20794c = f11;
        this.f20795d = f12;
        this.f20796e = f13;
    }

    @Override // gu.g
    public final float A() {
        return Math.max(this.f20795d, this.f20796e);
    }

    @Override // gu.g
    public final float F() {
        return Math.max(this.f20795d, this.f20796e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f20793b == fVar.f20793b && this.f20794c == fVar.f20794c && this.f20795d == fVar.f20795d && this.f20796e == fVar.f20796e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f20796e) + a2.b.a(a2.b.a(Float.hashCode(this.f20793b) * 31, this.f20794c, 31), this.f20795d, 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f20793b), Float.valueOf(this.f20794c), Float.valueOf(this.f20795d), Float.valueOf(this.f20796e)};
        String[] strArrSplit = "b;c;d;e".length() == 0 ? new String[0] : "b;c;d;e".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(f.class, sb2, "[");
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
}
