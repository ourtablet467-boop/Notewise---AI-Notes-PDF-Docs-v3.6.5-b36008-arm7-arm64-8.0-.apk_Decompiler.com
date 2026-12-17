package an;

import c9.tz.ShkgrRFrwilc;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class t0 extends k2.a {
    private final String email;
    private final cy.f0 reason;

    public t0(String str, cy.f0 f0Var) {
        this.email = str;
        this.reason = f0Var;
    }

    public String email() {
        return this.email;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t0) {
            t0 t0Var = (t0) obj;
            if (Objects.equals(this.email, t0Var.email) && Objects.equals(this.reason, t0Var.reason)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.email;
        cy.f0 f0Var = this.reason;
        return Objects.hashCode(f0Var) + (Objects.hashCode(str) * 31);
    }

    public cy.f0 reason() {
        return this.reason;
    }

    public final String toString() {
        Object[] objArr = {this.email, this.reason};
        String str = ShkgrRFrwilc.LPTHZSIq;
        String[] strArrSplit = str.length() == 0 ? new String[0] : str.split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(t0.class, sb2, "[");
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
