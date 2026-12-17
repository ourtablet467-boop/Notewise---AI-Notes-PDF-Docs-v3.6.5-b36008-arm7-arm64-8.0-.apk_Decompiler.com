package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class m0 extends k2.a {
    private final String readableAmount;
    private final String stripePaymentLink;

    public m0(String str, String str2) {
        this.readableAmount = str;
        this.stripePaymentLink = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m0) {
            m0 m0Var = (m0) obj;
            if (Objects.equals(this.readableAmount, m0Var.readableAmount) && Objects.equals(this.stripePaymentLink, m0Var.stripePaymentLink)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.readableAmount;
        String str2 = this.stripePaymentLink;
        return Objects.hashCode(str2) + (Objects.hashCode(str) * 31);
    }

    public String readableAmount() {
        return this.readableAmount;
    }

    public String stripePaymentLink() {
        return this.stripePaymentLink;
    }

    public final String toString() {
        Object[] objArr = {this.readableAmount, this.stripePaymentLink};
        String[] strArrSplit = "readableAmount;stripePaymentLink".length() == 0 ? new String[0] : "readableAmount;stripePaymentLink".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(m0.class, sb2, "[");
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
