package an;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends k2.a {
    private final List<String> completedFileUrls;
    private final double progress;

    public h(List<String> list, double d11) {
        this.completedFileUrls = list;
        this.progress = d11;
    }

    public List<String> completedFileUrls() {
        return this.completedFileUrls;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.progress == hVar.progress && Objects.equals(this.completedFileUrls, hVar.completedFileUrls)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        double d11 = this.progress;
        List<String> list = this.completedFileUrls;
        return Objects.hashCode(list) + (Double.hashCode(d11) * 31);
    }

    public double progress() {
        return this.progress;
    }

    public final String toString() {
        Object[] objArr = {this.completedFileUrls, Double.valueOf(this.progress)};
        String[] strArrSplit = "completedFileUrls;progress".length() == 0 ? new String[0] : "completedFileUrls;progress".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(h.class, sb2, "[");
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
