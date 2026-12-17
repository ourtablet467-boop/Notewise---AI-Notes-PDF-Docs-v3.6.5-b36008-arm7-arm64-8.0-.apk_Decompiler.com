package xt;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f45582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f45583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f45584d;

    public e(String str, int i11, d dVar) {
        this.f45582b = str;
        this.f45583c = i11;
        this.f45584d = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f45583c == eVar.f45583c && Objects.equals(this.f45582b, eVar.f45582b) && Objects.equals(this.f45584d, eVar.f45584d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f45584d) + a2.b.b(this.f45583c * 31, 31, this.f45582b);
    }

    public final String toString() {
        Object[] objArr = {this.f45582b, Integer.valueOf(this.f45583c), this.f45584d};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(e.class, sb2, "[");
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
