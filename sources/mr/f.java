package mr;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f29364b;

    public f(float f10) {
        this.f29364b = f10;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof f) && this.f29364b == ((f) obj).f29364b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f29364b) + (Boolean.hashCode(false) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f29364b)};
        String[] strArrSplit = com.huawei.hms.feature.dynamic.e.b.f10563a.length() == 0 ? new String[0] : com.huawei.hms.feature.dynamic.e.b.f10563a.split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(f.class, sb2, "[");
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
