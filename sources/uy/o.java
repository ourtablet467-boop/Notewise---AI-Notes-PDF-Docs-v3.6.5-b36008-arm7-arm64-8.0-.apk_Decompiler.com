package uy;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vy.d f41745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f41746c;

    public o(vy.d dVar, boolean z5) {
        this.f41745b = dVar;
        this.f41746c = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f41746c == oVar.f41746c && Objects.equals(this.f41745b, oVar.f41745b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f41745b) + (Boolean.hashCode(this.f41746c) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f41745b, Boolean.valueOf(this.f41746c)};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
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
