package vy;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f43635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f43636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f43637e;

    public a(int i11, int i12, int i13, String str) {
        this.f43634b = str;
        this.f43635c = i11;
        this.f43636d = i12;
        this.f43637e = i13;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f43635c == aVar.f43635c && this.f43636d == aVar.f43636d && this.f43637e == aVar.f43637e && Objects.equals(this.f43634b, aVar.f43634b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f43634b) + (((((this.f43635c * 31) + this.f43636d) * 31) + this.f43637e) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f43634b, Integer.valueOf(this.f43635c), Integer.valueOf(this.f43636d), Integer.valueOf(this.f43637e)};
        String[] strArrSplit = "b;c;d;e".length() == 0 ? new String[0] : "b;c;d;e".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(a.class, sb2, "[");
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
