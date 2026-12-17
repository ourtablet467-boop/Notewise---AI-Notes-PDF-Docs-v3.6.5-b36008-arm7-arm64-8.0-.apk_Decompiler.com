package ay;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final du.a f1877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1878c;

    public t(du.a aVar, int i11) {
        this.f1877b = aVar;
        this.f1878c = i11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f1878c == tVar.f1878c && Objects.equals(this.f1877b, tVar.f1877b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f1877b) + (this.f1878c * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f1877b, Integer.valueOf(this.f1878c)};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(t.class, sb2, "[");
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
