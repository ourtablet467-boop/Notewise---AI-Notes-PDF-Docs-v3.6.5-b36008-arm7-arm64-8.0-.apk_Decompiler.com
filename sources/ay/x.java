package ay;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1898c;

    public x(int i11, String str) {
        this.f1897b = i11;
        this.f1898c = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x) {
            x xVar = (x) obj;
            if (this.f1897b == xVar.f1897b && Objects.equals(this.f1898c, xVar.f1898c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f1898c) + (this.f1897b * 31);
    }

    public final String toString() {
        Object[] objArr = {Integer.valueOf(this.f1897b), this.f1898c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(x.class, sb2, "[");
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
