package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class u0 extends k2.a {
    private final com.yygg.note.app.api.dto.proto.q0 error;
    private final boolean isOtpSent;

    public u0(boolean z5, com.yygg.note.app.api.dto.proto.q0 q0Var) {
        this.isOtpSent = z5;
        this.error = q0Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u0) {
            u0 u0Var = (u0) obj;
            if (this.isOtpSent == u0Var.isOtpSent && Objects.equals(this.error, u0Var.error)) {
                return true;
            }
        }
        return false;
    }

    public com.yygg.note.app.api.dto.proto.q0 error() {
        return this.error;
    }

    public final int hashCode() {
        boolean z5 = this.isOtpSent;
        com.yygg.note.app.api.dto.proto.q0 q0Var = this.error;
        return Objects.hashCode(q0Var) + (Boolean.hashCode(z5) * 31);
    }

    public boolean isOtpSent() {
        return this.isOtpSent;
    }

    public final String toString() {
        Object[] objArr = {Boolean.valueOf(this.isOtpSent), this.error};
        String[] strArrSplit = "isOtpSent;error".length() == 0 ? new String[0] : "isOtpSent;error".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(u0.class, sb2, "[");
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
