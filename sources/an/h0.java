package an;

import java.util.Objects;
import lr.JO.FNWFiOIt;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h0 extends k2.a {
    private final ay.a locale;
    private final String stickerPackId;

    public h0(String str, ay.a aVar) {
        this.stickerPackId = str;
        this.locale = aVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h0) {
            h0 h0Var = (h0) obj;
            if (Objects.equals(this.stickerPackId, h0Var.stickerPackId) && Objects.equals(this.locale, h0Var.locale)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.stickerPackId;
        ay.a aVar = this.locale;
        return Objects.hashCode(aVar) + (Objects.hashCode(str) * 31);
    }

    public ay.a locale() {
        return this.locale;
    }

    public String stickerPackId() {
        return this.stickerPackId;
    }

    public final String toString() {
        Object[] objArr = {this.stickerPackId, this.locale};
        String str = FNWFiOIt.JPgwSfkkM;
        String[] strArrSplit = str.length() == 0 ? new String[0] : str.split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(h0.class, sb2, "[");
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
