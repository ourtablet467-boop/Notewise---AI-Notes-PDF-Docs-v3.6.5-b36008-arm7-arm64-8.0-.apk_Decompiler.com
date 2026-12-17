package yx;

import cy.u0;
import java.util.Objects;
import s.f;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f47182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f47183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f47184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f1 f47185g;

    public b(String str, String str2, String str3, Integer num, d dVar, f1 f1Var) {
        this.f47180b = str;
        this.f47181c = str2;
        this.f47182d = str3;
        this.f47183e = num;
        this.f47184f = dVar;
        this.f47185g = f1Var;
    }

    public static b m0(String str, u0 u0Var, f1 f1Var) {
        Integer numValueOf = null;
        String strO = u0Var.H() ? u0Var.B().o() : null;
        if (u0Var.H()) {
            numValueOf = Integer.valueOf(u0Var.B().getPageNumber());
        }
        return new b(str, null, strO, numValueOf, d.f47193e, f1Var);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (Objects.equals(this.f47180b, bVar.f47180b) && Objects.equals(this.f47181c, bVar.f47181c) && Objects.equals(this.f47182d, bVar.f47182d) && Objects.equals(this.f47183e, bVar.f47183e) && Objects.equals(this.f47184f, bVar.f47184f) && Objects.equals(this.f47185g, bVar.f47185g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f47185g) + ((Objects.hashCode(this.f47184f) + ((Objects.hashCode(this.f47183e) + a2.b.b(a2.b.b(Objects.hashCode(this.f47180b) * 31, 31, this.f47181c), 31, this.f47182d)) * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f47180b, this.f47181c, this.f47182d, this.f47183e, this.f47184f, this.f47185g};
        String[] strArrSplit = "b;c;d;e;f;g".length() == 0 ? new String[0] : "b;c;d;e;f;g".split(";");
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
