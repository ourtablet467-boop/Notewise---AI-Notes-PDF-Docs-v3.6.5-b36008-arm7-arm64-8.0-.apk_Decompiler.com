package qx;

import java.util.Objects;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class v0 extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f1 f37157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f37158d;

    public v0(String str, f1 f1Var, boolean z5) {
        this.f37156b = str;
        this.f37157c = f1Var;
        this.f37158d = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v0) {
            v0 v0Var = (v0) obj;
            if (this.f37158d == v0Var.f37158d && Objects.equals(this.f37156b, v0Var.f37156b) && Objects.equals(this.f37157c, v0Var.f37157c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f37157c) + a2.b.b(Boolean.hashCode(this.f37158d) * 31, 31, this.f37156b);
    }

    public final String toString() {
        Object[] objArr = {this.f37156b, this.f37157c, Boolean.valueOf(this.f37158d)};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(v0.class, sb2, "[");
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
