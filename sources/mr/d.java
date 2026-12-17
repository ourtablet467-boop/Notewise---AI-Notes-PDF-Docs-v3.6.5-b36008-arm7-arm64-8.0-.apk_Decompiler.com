package mr;

import cy.o3;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o3 f29352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29355e;

    public d(o3 o3Var, String str, boolean z5, boolean z11) {
        this.f29352b = o3Var;
        this.f29353c = str;
        this.f29354d = z5;
        this.f29355e = z11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f29354d == dVar.f29354d && this.f29355e == dVar.f29355e && Objects.equals(this.f29352b, dVar.f29352b) && Objects.equals(this.f29353c, dVar.f29353c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f29353c) + ((Objects.hashCode(this.f29352b) + k2.a.U(Boolean.hashCode(this.f29354d) * 31, 31, this.f29355e)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f29352b, this.f29353c, Boolean.valueOf(this.f29354d), Boolean.valueOf(this.f29355e)};
        String[] strArrSplit = "b;c;d;e".length() == 0 ? new String[0] : "b;c;d;e".split(";");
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
