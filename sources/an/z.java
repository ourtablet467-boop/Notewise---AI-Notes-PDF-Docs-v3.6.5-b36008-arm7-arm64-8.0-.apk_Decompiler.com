package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class z extends k2.a {
    private final String downloadUrl;
    private final String fileId;

    public z(String str, String str2) {
        this.fileId = str;
        this.downloadUrl = str2;
    }

    public String downloadUrl() {
        return this.downloadUrl;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z) {
            z zVar = (z) obj;
            if (Objects.equals(this.fileId, zVar.fileId) && Objects.equals(this.downloadUrl, zVar.downloadUrl)) {
                return true;
            }
        }
        return false;
    }

    public String fileId() {
        return this.fileId;
    }

    public final int hashCode() {
        String str = this.fileId;
        String str2 = this.downloadUrl;
        return Objects.hashCode(str2) + (Objects.hashCode(str) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.fileId, this.downloadUrl};
        String[] strArrSplit = "fileId;downloadUrl".length() == 0 ? new String[0] : "fileId;downloadUrl".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(z.class, sb2, "[");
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
