package zq;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48029b;

    public s(String str) {
        this.f48029b = str;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof s) && Objects.equals(this.f48029b, ((s) obj).f48029b) && "image/png".equals("image/png");
    }

    public final int hashCode() {
        return "image/png".hashCode() + (Objects.hashCode(this.f48029b) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f48029b};
        String[] strArrSplit = com.huawei.hms.feature.dynamic.e.b.f10563a.length() == 0 ? new String[0] : com.huawei.hms.feature.dynamic.e.b.f10563a.split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(s.class, sb2, "[");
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
