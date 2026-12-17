package py;

import java.util.Objects;
import s.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f36017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36018d;

    public a(String str, double d11, String str2) {
        this.f36016b = str;
        this.f36017c = d11;
        this.f36018d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f36017c == aVar.f36017c && Objects.equals(this.f36016b, aVar.f36016b) && Objects.equals(this.f36018d, aVar.f36018d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f36018d) + a2.b.b(Double.hashCode(this.f36017c) * 31, 31, this.f36016b);
    }

    public final String toString() {
        Object[] objArr = {this.f36016b, Double.valueOf(this.f36017c), this.f36018d};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        f.v(a.class, sb2, "[");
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
