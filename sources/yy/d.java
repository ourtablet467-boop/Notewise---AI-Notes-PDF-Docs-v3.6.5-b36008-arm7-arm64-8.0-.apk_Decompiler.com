package yy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final re.k f47212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final re.k f47213c;

    public d(re.k kVar, re.k kVar2) {
        this.f47212b = kVar;
        this.f47213c = kVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f47212b.equals(dVar.f47212b) && this.f47213c.equals(dVar.f47213c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f47213c.hashCode() + (this.f47212b.hashCode() * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f47212b, this.f47213c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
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
