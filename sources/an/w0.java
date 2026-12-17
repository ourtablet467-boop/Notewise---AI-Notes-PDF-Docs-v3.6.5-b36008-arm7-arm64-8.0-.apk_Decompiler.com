package an;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class w0 extends k2.a {
    private final List<com.yygg.note.app.api.dto.proto.j0> templates;

    public w0(List<com.yygg.note.app.api.dto.proto.j0> list) {
        this.templates = list;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof w0) && Objects.equals(this.templates, ((w0) obj).templates);
    }

    public final int hashCode() {
        return Objects.hashCode(this.templates);
    }

    public List<com.yygg.note.app.api.dto.proto.j0> templates() {
        return this.templates;
    }

    public final String toString() {
        Object[] objArr = {this.templates};
        String[] strArrSplit = "templates".length() == 0 ? new String[0] : "templates".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(w0.class, sb2, "[");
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
