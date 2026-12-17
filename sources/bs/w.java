package bs;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends k2.a implements x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bv.a f3458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3459d;

    public w(String str, bv.a aVar, int i11) {
        this.f3457b = str;
        this.f3458c = aVar;
        this.f3459d = i11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            w wVar = (w) obj;
            if (this.f3459d == wVar.f3459d && Objects.equals(this.f3457b, wVar.f3457b) && Objects.equals(this.f3458c, wVar.f3458c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f3458c) + a2.b.b(this.f3459d * 31, 31, this.f3457b);
    }

    public final String toString() {
        Object[] objArr = {this.f3457b, this.f3458c, Integer.valueOf(this.f3459d)};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(w.class, sb2, "[");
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
