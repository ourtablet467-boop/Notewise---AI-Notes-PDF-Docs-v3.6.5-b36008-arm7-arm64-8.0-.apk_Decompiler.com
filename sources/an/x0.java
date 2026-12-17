package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class x0 extends k2.a {
    private final cy.a0 deviceInfo;
    private final String message;
    private final String tag;
    private final String userId;

    public x0(String str, String str2, String str3, cy.a0 a0Var) {
        this.tag = str;
        this.userId = str2;
        this.message = str3;
        this.deviceInfo = a0Var;
    }

    public cy.a0 deviceInfo() {
        return this.deviceInfo;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x0) {
            x0 x0Var = (x0) obj;
            if (Objects.equals(this.tag, x0Var.tag) && Objects.equals(this.userId, x0Var.userId) && Objects.equals(this.message, x0Var.message) && Objects.equals(this.deviceInfo, x0Var.deviceInfo)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.tag;
        String str2 = this.userId;
        String str3 = this.message;
        cy.a0 a0Var = this.deviceInfo;
        return Objects.hashCode(a0Var) + a2.b.b(a2.b.b(Objects.hashCode(str) * 31, 31, str2), 31, str3);
    }

    public String message() {
        return this.message;
    }

    public String tag() {
        return this.tag;
    }

    public final String toString() {
        Object[] objArr = {this.tag, this.userId, this.message, this.deviceInfo};
        String[] strArrSplit = "tag;userId;message;deviceInfo".length() == 0 ? new String[0] : "tag;userId;message;deviceInfo".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(x0.class, sb2, "[");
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
