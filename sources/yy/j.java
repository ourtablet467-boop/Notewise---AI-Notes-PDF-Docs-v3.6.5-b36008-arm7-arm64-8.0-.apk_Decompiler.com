package yy;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends k2.a implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f47232c;

    public j(String str, long j11) {
        this.f47231b = str;
        this.f47232c = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f47232c == jVar.f47232c && Objects.equals(this.f47231b, jVar.f47231b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f47231b) + (Long.hashCode(this.f47232c) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f47231b, Long.valueOf(this.f47232c)};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(j.class, sb2, "[");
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
