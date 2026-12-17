package an;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends k2.a {
    private final List<com.yygg.note.app.api.dto.proto.h0> collections;

    public x(List<com.yygg.note.app.api.dto.proto.h0> list) {
        this.collections = list;
    }

    public List<com.yygg.note.app.api.dto.proto.h0> collections() {
        return this.collections;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof x) && Objects.equals(this.collections, ((x) obj).collections);
    }

    public final int hashCode() {
        return Objects.hashCode(this.collections);
    }

    public final String toString() {
        Object[] objArr = {this.collections};
        String[] strArrSplit = "collections".length() == 0 ? new String[0] : "collections".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(x.class, sb2, "[");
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
