package hu;

import cy.u;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f22587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f22588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f22589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f22590f;

    public n(String str, double d11, float f10, u uVar, boolean z5) {
        this.f22586b = str;
        this.f22587c = d11;
        this.f22588d = f10;
        this.f22589e = uVar;
        this.f22590f = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f22590f == nVar.f22590f && this.f22588d == nVar.f22588d && this.f22587c == nVar.f22587c && Objects.equals(this.f22586b, nVar.f22586b) && Objects.equals(this.f22589e, nVar.f22589e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f22589e) + a2.b.b((Double.hashCode(this.f22587c) + a2.b.a(Boolean.hashCode(this.f22590f) * 31, this.f22588d, 31)) * 31, 31, this.f22586b);
    }

    public final String toString() {
        Object[] objArr = {this.f22586b, Double.valueOf(this.f22587c), Float.valueOf(this.f22588d), this.f22589e, Boolean.valueOf(this.f22590f)};
        String[] strArrSplit = "b;c;d;e;f".length() == 0 ? new String[0] : "b;c;d;e;f".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(n.class, sb2, "[");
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
