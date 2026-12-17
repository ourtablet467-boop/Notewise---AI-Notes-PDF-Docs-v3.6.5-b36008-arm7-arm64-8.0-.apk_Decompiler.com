package ar;

import java.util.Objects;
import oq.TPLH.OKzW;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1445d;

    public l(int i11, String str, long j11) {
        this.f1443b = i11;
        this.f1444c = str;
        this.f1445d = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f1443b == lVar.f1443b && this.f1445d == lVar.f1445d && Objects.equals(this.f1444c, lVar.f1444c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f1444c) + df.f.c(this.f1443b * 31, 31, this.f1445d);
    }

    public final String toString() {
        Object[] objArr = {Integer.valueOf(this.f1443b), this.f1444c, Long.valueOf(this.f1445d)};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(l.class, sb2, OKzW.APszop);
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
