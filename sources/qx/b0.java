package qx;

import java.util.Objects;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36956b = iy.a.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f1 f36957c;

    public b0(f1 f1Var) {
        this.f36957c = f1Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            if (Objects.equals(this.f36956b, b0Var.f36956b) && Objects.equals(this.f36957c, b0Var.f36957c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f36957c) + (Objects.hashCode(this.f36956b) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f36956b, this.f36957c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(b0.class, sb2, "[");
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
