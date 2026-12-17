package op;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f33449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f33451g;

    public g(String str, String str2, String str3, boolean z5, boolean z11, boolean z12) {
        this.f33446b = str;
        this.f33447c = str2;
        this.f33448d = str3;
        this.f33449e = z5;
        this.f33450f = z11;
        this.f33451g = z12;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f33449e == gVar.f33449e && this.f33450f == gVar.f33450f && this.f33451g == gVar.f33451g && Objects.equals(this.f33446b, gVar.f33446b) && Objects.equals(this.f33447c, gVar.f33447c) && Objects.equals(this.f33448d, gVar.f33448d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f33448d) + a2.b.b(a2.b.b(k2.a.U(k2.a.U(Boolean.hashCode(this.f33449e) * 31, 31, this.f33450f), 31, this.f33451g), 31, this.f33446b), 31, this.f33447c);
    }

    public final String toString() {
        Object[] objArr = {this.f33446b, this.f33447c, this.f33448d, Boolean.valueOf(this.f33449e), Boolean.valueOf(this.f33450f), Boolean.valueOf(this.f33451g)};
        String[] strArrSplit = "b;c;d;e;f;g".length() == 0 ? new String[0] : "b;c;d;e;f;g".split(";");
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

    public g(String str, boolean z5) {
        this(str, null, null, z5, false, false);
    }
}
