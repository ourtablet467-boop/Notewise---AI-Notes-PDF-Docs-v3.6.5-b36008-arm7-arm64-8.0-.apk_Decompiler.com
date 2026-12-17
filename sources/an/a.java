package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k2.a {
    private final cy.a0 deviceInfo;
    private final String email;
    private final String licenseKey;
    private final String userId;

    public a(String str, String str2, String str3, cy.a0 a0Var) {
        this.email = str;
        this.licenseKey = str2;
        this.userId = str3;
        this.deviceInfo = a0Var;
    }

    public cy.a0 deviceInfo() {
        return this.deviceInfo;
    }

    public String email() {
        return this.email;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Objects.equals(this.email, aVar.email) && Objects.equals(this.licenseKey, aVar.licenseKey) && Objects.equals(this.userId, aVar.userId) && Objects.equals(this.deviceInfo, aVar.deviceInfo)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.email;
        String str2 = this.licenseKey;
        String str3 = this.userId;
        cy.a0 a0Var = this.deviceInfo;
        return Objects.hashCode(a0Var) + a2.b.b(a2.b.b(Objects.hashCode(str) * 31, 31, str2), 31, str3);
    }

    public String licenseKey() {
        return this.licenseKey;
    }

    public final String toString() {
        Object[] objArr = {this.email, this.licenseKey, this.userId, this.deviceInfo};
        String[] strArrSplit = "email;licenseKey;userId;deviceInfo".length() == 0 ? new String[0] : "email;licenseKey;userId;deviceInfo".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(a.class, sb2, "[");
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

    public String userId() {
        return this.userId;
    }
}
