package uy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f41742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f41743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f41744d;

    public n(int i11, int i12, int i13) {
        this.f41742b = i11;
        this.f41743c = i12;
        this.f41744d = i13;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f41742b == nVar.f41742b && this.f41743c == nVar.f41743c && this.f41744d == nVar.f41744d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f41742b * 31) + this.f41743c) * 31) + this.f41744d;
    }

    public final String toString() {
        Object[] objArr = {Integer.valueOf(this.f41742b), Integer.valueOf(this.f41743c), Integer.valueOf(this.f41744d)};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(n.class, sb2, "[");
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
