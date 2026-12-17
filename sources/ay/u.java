package ay;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1881d;

    public u(String str, int i11, int i12) {
        this.f1879b = str;
        this.f1880c = i11;
        this.f1881d = i12;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (this.f1880c == uVar.f1880c && this.f1881d == uVar.f1881d && Objects.equals(this.f1879b, uVar.f1879b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f1879b) + (((this.f1880c * 31) + this.f1881d) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f1879b, Integer.valueOf(this.f1880c), Integer.valueOf(this.f1881d)};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(u.class, sb2, "[");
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
