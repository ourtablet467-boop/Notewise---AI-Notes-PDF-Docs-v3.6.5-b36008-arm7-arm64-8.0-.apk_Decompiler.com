package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class v0 extends k2.a {
    private final Integer limit;
    private final ay.a locale;
    private final String query;

    public v0(ay.a aVar, String str, Integer num) {
        this.locale = aVar;
        this.query = str;
        this.limit = num;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v0) {
            v0 v0Var = (v0) obj;
            if (Objects.equals(this.locale, v0Var.locale) && Objects.equals(this.query, v0Var.query) && Objects.equals(this.limit, v0Var.limit)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        ay.a aVar = this.locale;
        String str = this.query;
        Integer num = this.limit;
        return Objects.hashCode(num) + a2.b.b(Objects.hashCode(aVar) * 31, 31, str);
    }

    public Integer limit() {
        return this.limit;
    }

    public ay.a locale() {
        return this.locale;
    }

    public String query() {
        return this.query;
    }

    public final String toString() {
        Object[] objArr = {this.locale, this.query, this.limit};
        String[] strArrSplit = "locale;query;limit".length() == 0 ? new String[0] : "locale;query;limit".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(v0.class, sb2, "[");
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
