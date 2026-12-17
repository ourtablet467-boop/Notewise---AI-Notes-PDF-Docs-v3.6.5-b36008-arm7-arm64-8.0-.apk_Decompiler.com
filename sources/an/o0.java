package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 extends k2.a {
    private final String noteId;
    private final String searchText;
    private final String userId;

    public o0(String str, String str2, String str3) {
        this.noteId = str;
        this.userId = str2;
        this.searchText = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o0) {
            o0 o0Var = (o0) obj;
            if (Objects.equals(this.noteId, o0Var.noteId) && Objects.equals(this.userId, o0Var.userId) && Objects.equals(this.searchText, o0Var.searchText)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.noteId;
        String str2 = this.userId;
        String str3 = this.searchText;
        return Objects.hashCode(str3) + a2.b.b(Objects.hashCode(str) * 31, 31, str2);
    }

    public String noteId() {
        return this.noteId;
    }

    public String searchText() {
        return this.searchText;
    }

    public final String toString() {
        Object[] objArr = {this.noteId, this.userId, this.searchText};
        String[] strArrSplit = "noteId;userId;searchText".length() == 0 ? new String[0] : "noteId;userId;searchText".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(o0.class, sb2, "[");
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
}
