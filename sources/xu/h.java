package xu;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f45692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f45693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f45694d;

    public h(float f10, float f11, float f12) {
        this.f45692b = f10;
        this.f45693c = f11;
        this.f45694d = f12;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f45692b == hVar.f45692b && this.f45693c == hVar.f45693c && this.f45694d == hVar.f45694d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f45694d) + a2.b.a(Float.hashCode(this.f45692b) * 31, this.f45693c, 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f45692b), Float.valueOf(this.f45693c), Float.valueOf(this.f45694d)};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(h.class, sb2, "[");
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
