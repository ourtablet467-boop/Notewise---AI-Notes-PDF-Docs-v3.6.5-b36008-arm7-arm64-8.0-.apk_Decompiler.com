package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 extends k2.a {
    private final String noteId;

    public e0(String str) {
        this.noteId = str;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof e0) && Objects.equals(this.noteId, ((e0) obj).noteId);
    }

    public final int hashCode() {
        return Objects.hashCode(this.noteId);
    }

    public String noteId() {
        return this.noteId;
    }

    public final String toString() {
        Object[] objArr = {this.noteId};
        String[] strArrSplit = "noteId".length() == 0 ? new String[0] : "noteId".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(e0.class, sb2, "[");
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
