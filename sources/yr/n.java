package yr;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f47030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f47031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f47032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f47033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f47034h;

    public n(String str, String str2, String str3, int i11, String str4, List list, boolean z5) {
        this.f47028b = str;
        this.f47029c = str2;
        this.f47030d = str3;
        this.f47031e = i11;
        this.f47032f = str4;
        this.f47033g = list;
        this.f47034h = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f47034h == nVar.f47034h && this.f47031e == nVar.f47031e && Objects.equals(this.f47028b, nVar.f47028b) && Objects.equals(this.f47029c, nVar.f47029c) && Objects.equals(this.f47030d, nVar.f47030d) && Objects.equals(this.f47032f, nVar.f47032f) && Objects.equals(this.f47033g, nVar.f47033g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f47033g) + a2.b.b(a2.b.b(a2.b.b(a2.b.b(((Boolean.hashCode(this.f47034h) * 31) + this.f47031e) * 31, 31, this.f47028b), 31, this.f47029c), 31, this.f47030d), 31, this.f47032f);
    }

    public final String toString() {
        Object[] objArr = {this.f47028b, this.f47029c, this.f47030d, Integer.valueOf(this.f47031e), this.f47032f, this.f47033g, Boolean.valueOf(this.f47034h)};
        String[] strArrSplit = "b;c;d;e;f;g;h".length() == 0 ? new String[0] : "b;c;d;e;f;g;h".split(";");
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
