package yw;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f47151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f47152d;

    public c(int i11, int i12, a aVar) {
        this.f47150b = i11;
        this.f47151c = i12;
        this.f47152d = aVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f47150b == cVar.f47150b && this.f47151c == cVar.f47151c && Objects.equals(this.f47152d, cVar.f47152d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f47152d) + (((this.f47150b * 31) + this.f47151c) * 31);
    }

    public final String toString() {
        Object[] objArr = {Integer.valueOf(this.f47150b), Integer.valueOf(this.f47151c), this.f47152d};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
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
