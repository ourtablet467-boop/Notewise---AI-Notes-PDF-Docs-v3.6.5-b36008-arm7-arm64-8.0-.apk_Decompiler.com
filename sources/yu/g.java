package yu;

import java.util.HashMap;
import java.util.Objects;
import uc.h2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h2 f47129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f47130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f47131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f47132e;

    public g(h2 h2Var, boolean z5) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        this.f47129b = h2Var;
        this.f47130c = z5;
        this.f47131d = map;
        this.f47132e = map2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f47130c == gVar.f47130c && Objects.equals(this.f47129b, gVar.f47129b) && Objects.equals(this.f47131d, gVar.f47131d) && Objects.equals(this.f47132e, gVar.f47132e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f47132e) + ((Objects.hashCode(this.f47131d) + ((Objects.hashCode(this.f47129b) + (Boolean.hashCode(this.f47130c) * 31)) * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f47129b, Boolean.valueOf(this.f47130c), this.f47131d, this.f47132e};
        String[] strArrSplit = "b;c;d;e".length() == 0 ? new String[0] : "b;c;d;e".split(";");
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
        sb2.append("]");
        return sb2.toString();
    }
}
