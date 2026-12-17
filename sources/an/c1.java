package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c1 extends k2.a {
    private final com.yygg.note.app.api.dto.proto.d0 client;
    private final String userId;
    private final String zipBytes;

    public c1(com.yygg.note.app.api.dto.proto.d0 d0Var, String str, String str2) {
        this.client = d0Var;
        this.userId = str;
        this.zipBytes = str2;
    }

    public com.yygg.note.app.api.dto.proto.d0 client() {
        return this.client;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c1) {
            c1 c1Var = (c1) obj;
            if (Objects.equals(this.client, c1Var.client) && Objects.equals(this.userId, c1Var.userId) && Objects.equals(this.zipBytes, c1Var.zipBytes)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        com.yygg.note.app.api.dto.proto.d0 d0Var = this.client;
        String str = this.userId;
        String str2 = this.zipBytes;
        return Objects.hashCode(str2) + a2.b.b(Objects.hashCode(d0Var) * 31, 31, str);
    }

    public final String toString() {
        Object[] objArr = {this.client, this.userId, this.zipBytes};
        String[] strArrSplit = "client;userId;zipBytes".length() == 0 ? new String[0] : "client;userId;zipBytes".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(c1.class, sb2, "[");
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

    public String zipBytes() {
        return this.zipBytes;
    }
}
