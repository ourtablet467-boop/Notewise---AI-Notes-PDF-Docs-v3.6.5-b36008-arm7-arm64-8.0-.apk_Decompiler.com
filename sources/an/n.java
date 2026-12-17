package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends k2.a {
    private final String fileId;
    private final String inputFormat;
    private final String outputFormat;
    private final String userId;

    public n(String str, String str2, String str3, String str4) {
        this.fileId = str;
        this.inputFormat = str2;
        this.outputFormat = str3;
        this.userId = str4;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (Objects.equals(this.fileId, nVar.fileId) && Objects.equals(this.inputFormat, nVar.inputFormat) && Objects.equals(this.outputFormat, nVar.outputFormat) && Objects.equals(this.userId, nVar.userId)) {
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
        String str2 = this.inputFormat;
        String str3 = this.outputFormat;
        String str4 = this.userId;
        return Objects.hashCode(str4) + a2.b.b(a2.b.b(Objects.hashCode(str) * 31, 31, str2), 31, str3);
    }

    public String inputFormat() {
        return this.inputFormat;
    }

    public String outputFormat() {
        return this.outputFormat;
    }

    public final String toString() {
        Object[] objArr = {this.fileId, this.inputFormat, this.outputFormat, this.userId};
        String[] strArrSplit = "fileId;inputFormat;outputFormat;userId".length() == 0 ? new String[0] : "fileId;inputFormat;outputFormat;userId".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(n.class, sb2, "[");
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
