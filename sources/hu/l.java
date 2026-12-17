package hu;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f22579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f22580c;

    public l(Integer num, o oVar) {
        this.f22579b = num;
        this.f22580c = oVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (Objects.equals(this.f22579b, lVar.f22579b) && Objects.equals(this.f22580c, lVar.f22580c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f22580c) + (Objects.hashCode(this.f22579b) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f22579b, this.f22580c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(l.class, sb2, "[");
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
