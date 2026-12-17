package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class r0 extends k2.a {
    private final String deviceName;
    private final String storePurchaseId;
    private final String templateId;
    private final String userId;

    public r0(String str, String str2, String str3, String str4) {
        this.userId = str;
        this.storePurchaseId = str2;
        this.templateId = str3;
        this.deviceName = str4;
    }

    public String deviceName() {
        return this.deviceName;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r0) {
            r0 r0Var = (r0) obj;
            if (Objects.equals(this.userId, r0Var.userId) && Objects.equals(this.storePurchaseId, r0Var.storePurchaseId) && Objects.equals(this.templateId, r0Var.templateId) && Objects.equals(this.deviceName, r0Var.deviceName)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.userId;
        String str2 = this.storePurchaseId;
        String str3 = this.templateId;
        String str4 = this.deviceName;
        return Objects.hashCode(str4) + a2.b.b(a2.b.b(Objects.hashCode(str) * 31, 31, str2), 31, str3);
    }

    public String storePurchaseId() {
        return this.storePurchaseId;
    }

    public String templateId() {
        return this.templateId;
    }

    public final String toString() {
        Object[] objArr = {this.userId, this.storePurchaseId, this.templateId, this.deviceName};
        String[] strArrSplit = "userId;storePurchaseId;templateId;deviceName".length() == 0 ? new String[0] : "userId;storePurchaseId;templateId;deviceName".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(r0.class, sb2, "[");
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
