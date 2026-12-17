package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends k2.a {
    private final String businessName;
    private final boolean isValid;

    public f(boolean z5, String str) {
        this.isValid = z5;
        this.businessName = str;
    }

    public String businessName() {
        return this.businessName;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.isValid == fVar.isValid && Objects.equals(this.businessName, fVar.businessName)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        boolean z5 = this.isValid;
        String str = this.businessName;
        return Objects.hashCode(str) + (Boolean.hashCode(z5) * 31);
    }

    public boolean isValid() {
        return this.isValid;
    }

    public final String toString() {
        Object[] objArr = {Boolean.valueOf(this.isValid), this.businessName};
        String[] strArrSplit = "isValid;businessName".length() == 0 ? new String[0] : "isValid;businessName".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(f.class, sb2, "[");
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
