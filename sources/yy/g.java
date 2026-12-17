package yy;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends k2.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f47223f = new g(false, null, false, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f47224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f47226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f47227e;

    public g(boolean z5, String str, boolean z11, boolean z12) {
        this.f47224b = z5;
        this.f47225c = str;
        this.f47226d = z11;
        this.f47227e = z12;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f47224b == gVar.f47224b && this.f47226d == gVar.f47226d && this.f47227e == gVar.f47227e && Objects.equals(this.f47225c, gVar.f47225c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f47225c) + k2.a.U(k2.a.U(Boolean.hashCode(this.f47224b) * 31, 31, this.f47226d), 31, this.f47227e);
    }

    public final String toString() {
        Object[] objArr = {Boolean.valueOf(this.f47224b), this.f47225c, Boolean.valueOf(this.f47226d), Boolean.valueOf(this.f47227e)};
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
