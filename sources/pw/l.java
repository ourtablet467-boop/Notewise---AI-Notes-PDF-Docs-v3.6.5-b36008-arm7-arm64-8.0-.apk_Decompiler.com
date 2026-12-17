package pw;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35901c;

    public l(int i11, int i12) {
        this.f35900b = i11;
        this.f35901c = i12;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f35900b == lVar.f35900b && this.f35901c == lVar.f35901c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f35900b * 31) + this.f35901c;
    }

    public final String toString() {
        Object[] objArr = {Integer.valueOf(this.f35900b), Integer.valueOf(this.f35901c)};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(l.class, sb2, "[");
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
