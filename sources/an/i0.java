package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 extends k2.a {
    private final com.yygg.note.app.api.dto.proto.d1 stickerPackInfo;

    public i0(com.yygg.note.app.api.dto.proto.d1 d1Var) {
        this.stickerPackInfo = d1Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof i0) && Objects.equals(this.stickerPackInfo, ((i0) obj).stickerPackInfo);
    }

    public final int hashCode() {
        return Objects.hashCode(this.stickerPackInfo);
    }

    public com.yygg.note.app.api.dto.proto.d1 stickerPackInfo() {
        return this.stickerPackInfo;
    }

    public final String toString() {
        Object[] objArr = {this.stickerPackInfo};
        String[] strArrSplit = "stickerPackInfo".length() == 0 ? new String[0] : "stickerPackInfo".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(i0.class, sb2, "[");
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
