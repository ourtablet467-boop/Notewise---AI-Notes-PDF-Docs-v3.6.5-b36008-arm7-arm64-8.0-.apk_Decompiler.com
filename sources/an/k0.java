package an;

import com.tonyodev.fetch2.database.xo.vkdmqDzoxZk;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class k0 extends k2.a {
    private final List<com.yygg.note.app.api.dto.proto.f1> stickerPacks;

    public k0(List<com.yygg.note.app.api.dto.proto.f1> list) {
        this.stickerPacks = list;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof k0) && Objects.equals(this.stickerPacks, ((k0) obj).stickerPacks);
    }

    public final int hashCode() {
        return Objects.hashCode(this.stickerPacks);
    }

    public List<com.yygg.note.app.api.dto.proto.f1> stickerPacks() {
        return this.stickerPacks;
    }

    public final String toString() {
        Object[] objArr = {this.stickerPacks};
        String[] strArrSplit = "stickerPacks".length() == 0 ? new String[0] : "stickerPacks".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(k0.class, sb2, "[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append(vkdmqDzoxZk.EejfYenlzQiTJHE);
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
