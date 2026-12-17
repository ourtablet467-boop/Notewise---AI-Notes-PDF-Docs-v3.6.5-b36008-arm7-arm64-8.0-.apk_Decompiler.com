package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class k1 extends k2.a {
    private final String largeUrl;
    private final String mediumUrl;
    private final String smallUrl;

    public k1(String str, String str2, String str3) {
        this.smallUrl = str;
        this.mediumUrl = str2;
        this.largeUrl = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k1) {
            k1 k1Var = (k1) obj;
            if (Objects.equals(this.smallUrl, k1Var.smallUrl) && Objects.equals(this.mediumUrl, k1Var.mediumUrl) && Objects.equals(this.largeUrl, k1Var.largeUrl)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.smallUrl;
        String str2 = this.mediumUrl;
        String str3 = this.largeUrl;
        return Objects.hashCode(str3) + a2.b.b(Objects.hashCode(str) * 31, 31, str2);
    }

    public String largeUrl() {
        return this.largeUrl;
    }

    public String mediumUrl() {
        return this.mediumUrl;
    }

    public String smallUrl() {
        return this.smallUrl;
    }

    public final String toString() {
        Object[] objArr = {this.smallUrl, this.mediumUrl, this.largeUrl};
        String[] strArrSplit = "smallUrl;mediumUrl;largeUrl".length() == 0 ? new String[0] : "smallUrl;mediumUrl;largeUrl".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(k1.class, sb2, "[");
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
