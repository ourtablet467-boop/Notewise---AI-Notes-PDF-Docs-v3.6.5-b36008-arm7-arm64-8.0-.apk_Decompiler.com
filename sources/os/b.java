package os;

import java.util.Objects;
import s.f;
import uc.f1;
import yx.c;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f1 f33528c;

    public b(int i11, f1 f1Var) {
        tc.b.f(!f1Var.isEmpty(), "matchInfoList cannot be empty");
        this.f33527b = i11;
        this.f33528c = f1Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f33527b == bVar.f33527b && Objects.equals(this.f33528c, bVar.f33528c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f33528c) + (this.f33527b * 31);
    }

    public final c m0() {
        return (c) this.f33528c.get(0);
    }

    public final String toString() {
        Object[] objArr = {Integer.valueOf(this.f33527b), this.f33528c};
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
