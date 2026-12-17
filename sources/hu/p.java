package hu;

import cy.u;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f22596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f22597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f22598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f22599f;

    public p(String str, double d11, float f10, u uVar, boolean z5) {
        this.f22595b = str;
        this.f22596c = d11;
        this.f22597d = f10;
        this.f22598e = uVar;
        this.f22599f = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f22599f == pVar.f22599f && this.f22597d == pVar.f22597d && this.f22596c == pVar.f22596c && Objects.equals(this.f22595b, pVar.f22595b) && Objects.equals(this.f22598e, pVar.f22598e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f22598e) + a2.b.b((Double.hashCode(this.f22596c) + a2.b.a(Boolean.hashCode(this.f22599f) * 31, this.f22597d, 31)) * 31, 31, this.f22595b);
    }

    public final String toString() {
        Object[] objArr = {this.f22595b, Double.valueOf(this.f22596c), Float.valueOf(this.f22597d), this.f22598e, Boolean.valueOf(this.f22599f)};
        String[] strArrSplit = "b;c;d;e;f".length() == 0 ? new String[0] : "b;c;d;e;f".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(p.class, sb2, "[");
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
