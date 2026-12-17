package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class q0 extends k2.a {
    private final com.yygg.note.app.api.dto.proto.f0 operationData;

    public q0(com.yygg.note.app.api.dto.proto.f0 f0Var) {
        this.operationData = f0Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof q0) && Objects.equals(this.operationData, ((q0) obj).operationData);
    }

    public final int hashCode() {
        return Objects.hashCode(this.operationData);
    }

    public com.yygg.note.app.api.dto.proto.f0 operationData() {
        return this.operationData;
    }

    public final String toString() {
        Object[] objArr = {this.operationData};
        String[] strArrSplit = "operationData".length() == 0 ? new String[0] : "operationData".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(q0.class, sb2, "[");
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
