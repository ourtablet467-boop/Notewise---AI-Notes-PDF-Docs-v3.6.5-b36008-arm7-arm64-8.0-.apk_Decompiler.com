package op;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f33452b;

    public h(boolean z5) {
        this.f33452b = z5;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof h) && this.f33452b == ((h) obj).f33452b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f33452b);
    }

    public final String toString() {
        Object[] objArr = {Boolean.valueOf(this.f33452b)};
        String[] strArrSplit = com.huawei.hms.feature.dynamic.e.b.f10563a.length() == 0 ? new String[0] : com.huawei.hms.feature.dynamic.e.b.f10563a.split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(h.class, sb2, "[");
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
