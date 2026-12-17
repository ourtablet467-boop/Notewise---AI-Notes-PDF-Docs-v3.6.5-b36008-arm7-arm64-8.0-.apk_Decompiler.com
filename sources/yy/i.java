package yy;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends k2.a implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f47230b;

    public i(long j11) {
        this.f47230b = j11;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof i) && this.f47230b == ((i) obj).f47230b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f47230b);
    }

    public final String toString() {
        Object[] objArr = {Long.valueOf(this.f47230b)};
        String[] strArrSplit = com.huawei.hms.feature.dynamic.e.b.f10563a.length() == 0 ? new String[0] : com.huawei.hms.feature.dynamic.e.b.f10563a.split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(i.class, sb2, "[");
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
