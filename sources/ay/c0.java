package ay;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1820c;

    public c0(String str, int i11) {
        this.f1819b = str;
        this.f1820c = i11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            if (this.f1820c == c0Var.f1820c && Objects.equals(this.f1819b, c0Var.f1819b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f1819b) + (this.f1820c * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f1819b, Integer.valueOf(this.f1820c)};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(c0.class, sb2, "[");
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
