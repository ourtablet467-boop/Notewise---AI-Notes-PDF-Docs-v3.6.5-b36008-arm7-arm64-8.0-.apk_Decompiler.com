package qt;

import java.util.Objects;
import s.f;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f36918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f1 f36919c;

    public a(f1 f1Var, f1 f1Var2) {
        this.f36918b = f1Var;
        this.f36919c = f1Var2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Objects.equals(this.f36918b, aVar.f36918b) && Objects.equals(this.f36919c, aVar.f36919c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f36919c) + (Objects.hashCode(this.f36918b) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f36918b, this.f36919c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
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
