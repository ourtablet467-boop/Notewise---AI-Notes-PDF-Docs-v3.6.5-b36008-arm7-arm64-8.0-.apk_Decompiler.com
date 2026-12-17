package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i1 extends k2.a {
    private final cy.a0 deviceInfo;
    private final String email;
    private final String otp;
    private final String userId;

    public i1(String str, String str2, String str3, cy.a0 a0Var) {
        this.email = str;
        this.otp = str2;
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
        if (obj instanceof i1) {
            i1 i1Var = (i1) obj;
            if (Objects.equals(this.email, i1Var.email) && Objects.equals(this.otp, i1Var.otp) && Objects.equals(this.userId, i1Var.userId) && Objects.equals(this.deviceInfo, i1Var.deviceInfo)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.email;
        String str2 = this.otp;
        String str3 = this.userId;
        cy.a0 a0Var = this.deviceInfo;
        return Objects.hashCode(a0Var) + a2.b.b(a2.b.b(Objects.hashCode(str) * 31, 31, str2), 31, str3);
    }

    public String otp() {
        return this.otp;
    }

    public final String toString() {
        Object[] objArr = {this.email, this.otp, this.userId, this.deviceInfo};
        String[] strArrSplit = "email;otp;userId;deviceInfo".length() == 0 ? new String[0] : "email;otp;userId;deviceInfo".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(i1.class, sb2, "[");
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
