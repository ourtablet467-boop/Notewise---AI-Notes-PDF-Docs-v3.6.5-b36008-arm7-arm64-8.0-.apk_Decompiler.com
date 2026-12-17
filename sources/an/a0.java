package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 extends k2.a {
    private final ay.a locale;
    private final String templateId;
    private final String userId;

    public a0(String str, ay.a aVar, String str2) {
        this.userId = str;
        this.locale = aVar;
        this.templateId = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a0) {
            a0 a0Var = (a0) obj;
            if (Objects.equals(this.userId, a0Var.userId) && Objects.equals(this.locale, a0Var.locale) && Objects.equals(this.templateId, a0Var.templateId)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.userId;
        ay.a aVar = this.locale;
        String str2 = this.templateId;
        return Objects.hashCode(str2) + ((Objects.hashCode(aVar) + (Objects.hashCode(str) * 31)) * 31);
    }

    public ay.a locale() {
        return this.locale;
    }

    public String templateId() {
        return this.templateId;
    }

    public final String toString() {
        Object[] objArr = {this.userId, this.locale, this.templateId};
        String[] strArrSplit = "userId;locale;templateId".length() == 0 ? new String[0] : "userId;locale;templateId".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(a0.class, sb2, "[");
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
