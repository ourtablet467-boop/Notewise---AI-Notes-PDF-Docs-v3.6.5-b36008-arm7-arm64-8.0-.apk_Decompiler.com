package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b1 extends k2.a {
    private final String imageBytes;
    private final String imageContentType;

    public b1(String str, String str2) {
        this.imageBytes = str;
        this.imageContentType = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b1) {
            b1 b1Var = (b1) obj;
            if (Objects.equals(this.imageBytes, b1Var.imageBytes) && Objects.equals(this.imageContentType, b1Var.imageContentType)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.imageBytes;
        String str2 = this.imageContentType;
        return Objects.hashCode(str2) + (Objects.hashCode(str) * 31);
    }

    public String imageBytes() {
        return this.imageBytes;
    }

    public String imageContentType() {
        return this.imageContentType;
    }

    public final String toString() {
        Object[] objArr = {this.imageBytes, this.imageContentType};
        String[] strArrSplit = "imageBytes;imageContentType".length() == 0 ? new String[0] : "imageBytes;imageContentType".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(b1.class, sb2, "[");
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
