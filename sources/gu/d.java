package gu;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends k2.a implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f20775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f20776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f20777d;

    public d(float f10, float f11, float f12) {
        this.f20775b = f10;
        this.f20776c = f11;
        this.f20777d = f12;
    }

    @Override // gu.g
    public final float A() {
        return this.f20777d;
    }

    @Override // gu.g
    public final float F() {
        return this.f20777d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f20775b == dVar.f20775b && this.f20776c == dVar.f20776c && this.f20777d == dVar.f20777d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f20777d) + a2.b.a(Float.hashCode(this.f20775b) * 31, this.f20776c, 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f20775b), Float.valueOf(this.f20776c), Float.valueOf(this.f20777d)};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(d.class, sb2, "[");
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
