package ar;

import br.p;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f1442d;

    public k(String str, String str2, p pVar) {
        this.f1440b = str;
        this.f1441c = str2;
        this.f1442d = pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (this.f1440b.equals(kVar.f1440b) && Objects.equals(this.f1441c, kVar.f1441c) && Objects.equals(this.f1442d, kVar.f1442d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1440b, this.f1441c, this.f1442d);
    }

    public final String toString() {
        Object[] objArr = {this.f1440b, this.f1441c, this.f1442d};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(k.class, sb2, "[");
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
