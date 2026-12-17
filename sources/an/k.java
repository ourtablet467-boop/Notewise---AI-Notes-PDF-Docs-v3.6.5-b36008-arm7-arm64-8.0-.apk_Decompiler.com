package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends k2.a {
    private final String activationCode;
    private final cy.c0 deviceInfo;
    private final String userEmail;

    public k(String str, String str2, cy.c0 c0Var) {
        this.userEmail = str;
        this.activationCode = str2;
        this.deviceInfo = c0Var;
    }

    public String activationCode() {
        return this.activationCode;
    }

    public cy.c0 deviceInfo() {
        return this.deviceInfo;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (Objects.equals(this.userEmail, kVar.userEmail) && Objects.equals(this.activationCode, kVar.activationCode) && Objects.equals(this.deviceInfo, kVar.deviceInfo)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.userEmail;
        String str2 = this.activationCode;
        cy.c0 c0Var = this.deviceInfo;
        return Objects.hashCode(c0Var) + a2.b.b(Objects.hashCode(str) * 31, 31, str2);
    }

    public final String toString() {
        Object[] objArr = {this.userEmail, this.activationCode, this.deviceInfo};
        String[] strArrSplit = "userEmail;activationCode;deviceInfo".length() == 0 ? new String[0] : "userEmail;activationCode;deviceInfo".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(k.class, sb2, "[");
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

    public String userEmail() {
        return this.userEmail;
    }
}
