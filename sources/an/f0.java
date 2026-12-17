package an;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 extends k2.a {
    private final List<com.yygg.note.app.api.dto.proto.h1> editors;
    private final boolean isPublic;
    private final String noteId;
    private final String ownerId;
    private final String ownerName;
    private final List<com.yygg.note.app.api.dto.proto.h1> viewers;

    public f0(String str, String str2, String str3, boolean z5, List<com.yygg.note.app.api.dto.proto.h1> list, List<com.yygg.note.app.api.dto.proto.h1> list2) {
        this.noteId = str;
        this.ownerId = str2;
        this.ownerName = str3;
        this.isPublic = z5;
        this.editors = list;
        this.viewers = list2;
    }

    public List<com.yygg.note.app.api.dto.proto.h1> editors() {
        return this.editors;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f0) {
            f0 f0Var = (f0) obj;
            if (this.isPublic == f0Var.isPublic && Objects.equals(this.noteId, f0Var.noteId) && Objects.equals(this.ownerId, f0Var.ownerId) && Objects.equals(this.ownerName, f0Var.ownerName) && Objects.equals(this.editors, f0Var.editors) && Objects.equals(this.viewers, f0Var.viewers)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        boolean z5 = this.isPublic;
        String str = this.noteId;
        String str2 = this.ownerId;
        String str3 = this.ownerName;
        List<com.yygg.note.app.api.dto.proto.h1> list = this.editors;
        List<com.yygg.note.app.api.dto.proto.h1> list2 = this.viewers;
        return Objects.hashCode(list2) + ((Objects.hashCode(list) + a2.b.b(a2.b.b(a2.b.b(Boolean.hashCode(z5) * 31, 31, str), 31, str2), 31, str3)) * 31);
    }

    public boolean isPublic() {
        return this.isPublic;
    }

    public String noteId() {
        return this.noteId;
    }

    public String ownerId() {
        return this.ownerId;
    }

    public String ownerName() {
        return this.ownerName;
    }

    public final String toString() {
        Object[] objArr = {this.noteId, this.ownerId, this.ownerName, Boolean.valueOf(this.isPublic), this.editors, this.viewers};
        String[] strArrSplit = "noteId;ownerId;ownerName;isPublic;editors;viewers".length() == 0 ? new String[0] : "noteId;ownerId;ownerName;isPublic;editors;viewers".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(f0.class, sb2, "[");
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

    public List<com.yygg.note.app.api.dto.proto.h1> viewers() {
        return this.viewers;
    }
}
