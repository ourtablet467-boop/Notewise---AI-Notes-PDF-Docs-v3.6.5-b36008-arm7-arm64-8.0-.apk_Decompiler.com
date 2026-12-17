package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j1 extends k2.a {
    private final com.yygg.note.app.api.dto.proto.j1 error;
    private final String unlimitedLicenseKey;

    public j1(String str, com.yygg.note.app.api.dto.proto.j1 j1Var) {
        this.unlimitedLicenseKey = str;
        this.error = j1Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j1) {
            j1 j1Var = (j1) obj;
            if (Objects.equals(this.unlimitedLicenseKey, j1Var.unlimitedLicenseKey) && Objects.equals(this.error, j1Var.error)) {
                return true;
            }
        }
        return false;
    }

    public com.yygg.note.app.api.dto.proto.j1 error() {
        return this.error;
    }

    public final int hashCode() {
        String str = this.unlimitedLicenseKey;
        com.yygg.note.app.api.dto.proto.j1 j1Var = this.error;
        return Objects.hashCode(j1Var) + (Objects.hashCode(str) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.unlimitedLicenseKey, this.error};
        String[] strArrSplit = "unlimitedLicenseKey;error".length() == 0 ? new String[0] : "unlimitedLicenseKey;error".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(j1.class, sb2, "[");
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

    public String unlimitedLicenseKey() {
        return this.unlimitedLicenseKey;
    }
}
