package hu;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22594e;

    public o(int i11, int i12, int i13, int i14) {
        this.f22591b = i11;
        this.f22592c = i12;
        this.f22593d = i13;
        this.f22594e = i14;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f22591b == oVar.f22591b && this.f22592c == oVar.f22592c && this.f22593d == oVar.f22593d && this.f22594e == oVar.f22594e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f22591b * 31) + this.f22592c) * 31) + this.f22593d) * 31) + this.f22594e;
    }

    public final String toString() {
        Object[] objArr = {Integer.valueOf(this.f22591b), Integer.valueOf(this.f22592c), Integer.valueOf(this.f22593d), Integer.valueOf(this.f22594e)};
        String[] strArrSplit = "b;c;d;e".length() == 0 ? new String[0] : "b;c;d;e".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(o.class, sb2, "[");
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
