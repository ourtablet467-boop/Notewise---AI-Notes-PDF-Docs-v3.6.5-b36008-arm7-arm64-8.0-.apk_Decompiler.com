package xu;

import java.util.Objects;
import uc.f1;
import ud.mSe.SRcMOMBVE;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f45690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f45691c;

    public g(int i11, f1 f1Var) {
        this.f45690b = f1Var;
        this.f45691c = i11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f45691c == gVar.f45691c && Objects.equals(this.f45690b, gVar.f45690b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f45690b) + (this.f45691c * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f45690b, Integer.valueOf(this.f45691c)};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(g.class, sb2, "[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append(SRcMOMBVE.cke);
        return sb2.toString();
    }
}
