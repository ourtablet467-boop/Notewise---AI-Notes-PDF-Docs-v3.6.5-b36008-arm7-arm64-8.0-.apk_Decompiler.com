package an;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h1 extends k2.a {
    private final List<String> successfulPageIds;

    public h1(List<String> list) {
        this.successfulPageIds = list;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof h1) && Objects.equals(this.successfulPageIds, ((h1) obj).successfulPageIds);
    }

    public final int hashCode() {
        return Objects.hashCode(this.successfulPageIds);
    }

    public List<String> successfulPageIds() {
        return this.successfulPageIds;
    }

    public final String toString() {
        Object[] objArr = {this.successfulPageIds};
        String[] strArrSplit = "successfulPageIds".length() == 0 ? new String[0] : "successfulPageIds".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(h1.class, sb2, "[");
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
