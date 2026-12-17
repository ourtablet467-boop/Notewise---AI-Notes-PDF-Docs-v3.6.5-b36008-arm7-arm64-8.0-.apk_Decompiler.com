package ay;

import java.util.Objects;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f1821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1822c;

    public d(String str, f1 f1Var) {
        this.f1821b = f1Var;
        this.f1822c = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (Objects.equals(this.f1821b, dVar.f1821b) && Objects.equals(this.f1822c, dVar.f1822c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f1822c) + (Objects.hashCode(this.f1821b) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f1821b, this.f1822c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(d.class, sb2, "[");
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
