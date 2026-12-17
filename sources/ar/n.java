package ar;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final br.f f1454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1456d;

    public n(br.f fVar, int i11, boolean z5) {
        this.f1454b = fVar;
        this.f1455c = i11;
        this.f1456d = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f1456d == nVar.f1456d && this.f1455c == nVar.f1455c && Objects.equals(this.f1454b, nVar.f1454b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f1454b) + (((Boolean.hashCode(this.f1456d) * 31) + this.f1455c) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f1454b, Integer.valueOf(this.f1455c), Boolean.valueOf(this.f1456d)};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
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
