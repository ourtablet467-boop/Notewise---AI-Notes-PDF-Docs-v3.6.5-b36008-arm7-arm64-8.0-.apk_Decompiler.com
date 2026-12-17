package bs;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends k2.a implements s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bv.a f3429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3430d;

    public r(String str, bv.a aVar, int i11) {
        this.f3428b = str;
        this.f3429c = aVar;
        this.f3430d = i11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f3430d == rVar.f3430d && Objects.equals(this.f3428b, rVar.f3428b) && Objects.equals(this.f3429c, rVar.f3429c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f3429c) + a2.b.b(this.f3430d * 31, 31, this.f3428b);
    }

    public final String toString() {
        Object[] objArr = {this.f3428b, this.f3429c, Integer.valueOf(this.f3430d)};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(r.class, sb2, "[");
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
