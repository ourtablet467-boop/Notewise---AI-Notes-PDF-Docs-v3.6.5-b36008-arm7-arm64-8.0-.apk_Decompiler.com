package pw;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f35967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35969d;

    public t(s sVar, boolean z5, boolean z11) {
        this.f35967b = sVar;
        this.f35968c = z5;
        this.f35969d = z11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f35968c == tVar.f35968c && this.f35969d == tVar.f35969d && Objects.equals(this.f35967b, tVar.f35967b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f35967b) + k2.a.U(Boolean.hashCode(this.f35968c) * 31, 31, this.f35969d);
    }

    public final String toString() {
        Object[] objArr = {this.f35967b, Boolean.valueOf(this.f35968c), Boolean.valueOf(this.f35969d)};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(t.class, sb2, "[");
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
