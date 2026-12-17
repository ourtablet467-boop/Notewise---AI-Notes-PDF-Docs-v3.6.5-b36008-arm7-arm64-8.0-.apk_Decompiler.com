package dv;

import java.util.Objects;
import s.f;
import uc.f1;
import uc.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends k2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f17077d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f17078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f1 f17079c;

    static {
        int i11 = f1.f41183c;
        w3 w3Var = w3.f41348e;
        f17077d = new b(w3Var, w3Var);
    }

    public b(f1 f1Var, f1 f1Var2) {
        this.f17078b = f1Var;
        this.f17079c = f1Var2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (Objects.equals(this.f17078b, bVar.f17078b) && Objects.equals(this.f17079c, bVar.f17079c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f17079c) + (Objects.hashCode(this.f17078b) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f17078b, this.f17079c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        f.v(b.class, sb2, "[");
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
