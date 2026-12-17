package ay;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f1842d;

    public h(byte[] bArr, int i11, int i12) {
        this.f1840b = i11;
        this.f1841c = i12;
        this.f1842d = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f1840b == hVar.f1840b && this.f1841c == hVar.f1841c && Objects.equals(this.f1842d, hVar.f1842d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f1842d) + (((this.f1840b * 31) + this.f1841c) * 31);
    }

    public final String toString() {
        Object[] objArr = {Integer.valueOf(this.f1840b), Integer.valueOf(this.f1841c), this.f1842d};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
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
