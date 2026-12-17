package vy;

import java.util.Objects;
import uc.h2;
import x20.WOEw.iMNzeJvskFp;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h2 f43652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h2 f43653c;

    public d(h2 h2Var, h2 h2Var2) {
        this.f43652b = h2Var;
        this.f43653c = h2Var2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (Objects.equals(this.f43652b, dVar.f43652b) && Objects.equals(this.f43653c, dVar.f43653c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f43653c) + (Objects.hashCode(this.f43652b) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f43652b, this.f43653c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(d.class, sb2, "[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(iMNzeJvskFp.xOISpP);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
