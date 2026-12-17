package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class s0 extends k2.a {
    private final String referralCode;

    public s0(String str) {
        this.referralCode = str;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof s0) && Objects.equals(this.referralCode, ((s0) obj).referralCode);
    }

    public final int hashCode() {
        return Objects.hashCode(this.referralCode);
    }

    public String referralCode() {
        return this.referralCode;
    }

    public final String toString() {
        Object[] objArr = {this.referralCode};
        String[] strArrSplit = "referralCode".length() == 0 ? new String[0] : "referralCode".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(s0.class, sb2, "[");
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
