package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends k2.a {
    private final String templateId;
    private final String userId;

    public y(String str, String str2) {
        this.userId = str;
        this.templateId = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y) {
            y yVar = (y) obj;
            if (Objects.equals(this.userId, yVar.userId) && Objects.equals(this.templateId, yVar.templateId)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.userId;
        String str2 = this.templateId;
        return Objects.hashCode(str2) + (Objects.hashCode(str) * 31);
    }

    public String templateId() {
        return this.templateId;
    }

    public final String toString() {
        Object[] objArr = {this.userId, this.templateId};
        String[] strArrSplit = "userId;templateId".length() == 0 ? new String[0] : "userId;templateId".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(y.class, sb2, "[");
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
