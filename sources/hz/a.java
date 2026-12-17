package hz;

import cy.w3;
import java.util.Objects;
import s.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w3 f22639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f22640c;

    public a(w3 w3Var, boolean z5) {
        this.f22639b = w3Var;
        this.f22640c = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f22640c == aVar.f22640c && Objects.equals(this.f22639b, aVar.f22639b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f22639b) + (Boolean.hashCode(this.f22640c) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f22639b, Boolean.valueOf(this.f22640c)};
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
