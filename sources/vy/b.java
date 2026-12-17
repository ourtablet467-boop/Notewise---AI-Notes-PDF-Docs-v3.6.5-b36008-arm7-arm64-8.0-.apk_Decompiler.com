package vy;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f43639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f43640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f43641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f43642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f43643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f43644h;

    public b(String str, String str2, String str3, int i11, boolean z5, int i12, int i13) {
        this.f43638b = str;
        this.f43639c = str2;
        this.f43640d = str3;
        this.f43641e = i11;
        this.f43642f = z5;
        this.f43643g = i12;
        this.f43644h = i13;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f43642f == bVar.f43642f && this.f43641e == bVar.f43641e && this.f43643g == bVar.f43643g && this.f43644h == bVar.f43644h && Objects.equals(this.f43638b, bVar.f43638b) && Objects.equals(this.f43639c, bVar.f43639c) && Objects.equals(this.f43640d, bVar.f43640d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f43640d) + a2.b.b(a2.b.b(((((((Boolean.hashCode(this.f43642f) * 31) + this.f43641e) * 31) + this.f43643g) * 31) + this.f43644h) * 31, 31, this.f43638b), 31, this.f43639c);
    }

    public final String toString() {
        Object[] objArr = {this.f43638b, this.f43639c, this.f43640d, Integer.valueOf(this.f43641e), Boolean.valueOf(this.f43642f), Integer.valueOf(this.f43643g), Integer.valueOf(this.f43644h)};
        String[] strArrSplit = "b;c;d;e;f;g;h".length() == 0 ? new String[0] : "b;c;d;e;f;g;h".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(b.class, sb2, "[");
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
