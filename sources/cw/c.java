package cw;

import java.util.Objects;
import s.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15695d;

    public c(String str, int i11, int i12) {
        this.f15693b = str;
        this.f15694c = i11;
        this.f15695d = i12;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f15694c == cVar.f15694c && this.f15695d == cVar.f15695d && Objects.equals(this.f15693b, cVar.f15693b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f15693b) + (((this.f15694c * 31) + this.f15695d) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f15693b, Integer.valueOf(this.f15694c), Integer.valueOf(this.f15695d)};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        f.v(c.class, sb2, "[");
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
