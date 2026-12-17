package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d1 extends k2.a {
    private final long sizeBytes;
    private final String uploadId;

    public d1(String str, long j11) {
        this.uploadId = str;
        this.sizeBytes = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d1) {
            d1 d1Var = (d1) obj;
            if (this.sizeBytes == d1Var.sizeBytes && Objects.equals(this.uploadId, d1Var.uploadId)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.sizeBytes;
        String str = this.uploadId;
        return Objects.hashCode(str) + (Long.hashCode(j11) * 31);
    }

    public long sizeBytes() {
        return this.sizeBytes;
    }

    public final String toString() {
        Object[] objArr = {this.uploadId, Long.valueOf(this.sizeBytes)};
        String[] strArrSplit = "uploadId;sizeBytes".length() == 0 ? new String[0] : "uploadId;sizeBytes".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(d1.class, sb2, "[");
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

    public String uploadId() {
        return this.uploadId;
    }
}
