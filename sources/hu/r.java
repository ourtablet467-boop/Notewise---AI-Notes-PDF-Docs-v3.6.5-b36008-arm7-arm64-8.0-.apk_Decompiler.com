package hu;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22603c;

    public r(int i11, int i12) {
        this.f22602b = i11;
        this.f22603c = i12;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f22602b == rVar.f22602b && this.f22603c == rVar.f22603c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f22602b * 31) + this.f22603c;
    }

    public final String toString() {
        Object[] objArr = {Integer.valueOf(this.f22602b), Integer.valueOf(this.f22603c)};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(r.class, sb2, "[");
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
