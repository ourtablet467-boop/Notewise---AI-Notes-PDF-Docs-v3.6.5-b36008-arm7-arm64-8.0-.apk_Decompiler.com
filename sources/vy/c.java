package vy;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f43646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f43647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f43648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f43649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f43650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f43651h;

    public c(String str, String str2, int i11, String str3, int i12, int i13, int i14) {
        this.f43645b = str;
        this.f43646c = str2;
        this.f43647d = i11;
        this.f43648e = str3;
        this.f43649f = i12;
        this.f43650g = i13;
        this.f43651h = i14;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f43647d == cVar.f43647d && this.f43649f == cVar.f43649f && this.f43650g == cVar.f43650g && this.f43651h == cVar.f43651h && Objects.equals(this.f43645b, cVar.f43645b) && Objects.equals(this.f43646c, cVar.f43646c) && Objects.equals(this.f43648e, cVar.f43648e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f43648e) + a2.b.b(a2.b.b(((((((this.f43647d * 31) + this.f43649f) * 31) + this.f43650g) * 31) + this.f43651h) * 31, 31, this.f43645b), 31, this.f43646c);
    }

    public final String toString() {
        Object[] objArr = {this.f43645b, this.f43646c, Integer.valueOf(this.f43647d), this.f43648e, Integer.valueOf(this.f43649f), Integer.valueOf(this.f43650g), Integer.valueOf(this.f43651h)};
        String[] strArrSplit = "b;c;d;e;f;g;h".length() == 0 ? new String[0] : "b;c;d;e;f;g;h".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(c.class, sb2, "[");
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
