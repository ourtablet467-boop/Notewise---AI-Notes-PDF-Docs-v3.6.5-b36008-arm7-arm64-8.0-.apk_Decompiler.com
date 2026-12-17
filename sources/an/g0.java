package an;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 extends k2.a {
    private final String referralCode;
    private final List<z0> referrals;

    public g0(String str, List<z0> list) {
        this.referralCode = str;
        this.referrals = list;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g0) {
            g0 g0Var = (g0) obj;
            if (Objects.equals(this.referralCode, g0Var.referralCode) && Objects.equals(this.referrals, g0Var.referrals)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.referralCode;
        List<z0> list = this.referrals;
        return Objects.hashCode(list) + (Objects.hashCode(str) * 31);
    }

    public String referralCode() {
        return this.referralCode;
    }

    public List<z0> referrals() {
        return this.referrals;
    }

    public final String toString() {
        Object[] objArr = {this.referralCode, this.referrals};
        String[] strArrSplit = "referralCode;referrals".length() == 0 ? new String[0] : "referralCode;referrals".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(g0.class, sb2, "[");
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
