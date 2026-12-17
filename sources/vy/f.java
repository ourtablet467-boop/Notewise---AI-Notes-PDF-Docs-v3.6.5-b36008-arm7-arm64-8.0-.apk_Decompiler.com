package vy;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f43662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f43663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f43664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f43665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f43666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f43667h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f43668i;

    public f(String str, String str2, int i11, String str3, String str4, boolean z5, boolean z11, int i12) {
        this.f43661b = str;
        this.f43662c = str2;
        this.f43663d = i11;
        this.f43664e = str3;
        this.f43665f = str4;
        this.f43666g = z5;
        this.f43667h = z11;
        this.f43668i = i12;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f43666g == fVar.f43666g && this.f43667h == fVar.f43667h && this.f43663d == fVar.f43663d && this.f43668i == fVar.f43668i && Objects.equals(this.f43661b, fVar.f43661b) && Objects.equals(this.f43662c, fVar.f43662c) && Objects.equals(this.f43664e, fVar.f43664e) && Objects.equals(this.f43665f, fVar.f43665f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f43665f) + a2.b.b(a2.b.b(a2.b.b((((((Boolean.hashCode(this.f43667h) + (Boolean.hashCode(this.f43666g) * 31)) * 31) + this.f43663d) * 31) + this.f43668i) * 31, 31, this.f43661b), 31, this.f43662c), 31, this.f43664e);
    }

    public final String toString() {
        Object[] objArr = {this.f43661b, this.f43662c, Integer.valueOf(this.f43663d), this.f43664e, this.f43665f, Boolean.valueOf(this.f43666g), Boolean.valueOf(this.f43667h), Integer.valueOf(this.f43668i)};
        String[] strArrSplit = "b;c;d;e;f;g;h;i".length() == 0 ? new String[0] : "b;c;d;e;f;g;h;i".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(f.class, sb2, "[");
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
