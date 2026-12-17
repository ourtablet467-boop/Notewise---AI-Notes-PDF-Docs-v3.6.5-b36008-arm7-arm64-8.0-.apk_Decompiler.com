package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends k2.a {
    private final Integer limitPerCollection;
    private final ay.a locale;

    public w(ay.a aVar, Integer num) {
        this.locale = aVar;
        this.limitPerCollection = num;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            w wVar = (w) obj;
            if (Objects.equals(this.locale, wVar.locale) && Objects.equals(this.limitPerCollection, wVar.limitPerCollection)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        ay.a aVar = this.locale;
        Integer num = this.limitPerCollection;
        return Objects.hashCode(num) + (Objects.hashCode(aVar) * 31);
    }

    public Integer limitPerCollection() {
        return this.limitPerCollection;
    }

    public ay.a locale() {
        return this.locale;
    }

    public final String toString() {
        Object[] objArr = {this.locale, this.limitPerCollection};
        String[] strArrSplit = "locale;limitPerCollection".length() == 0 ? new String[0] : "locale;limitPerCollection".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(w.class, sb2, "[");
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
