package nw;

import s.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f31060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31061c;

    public d(long j11, boolean z5) {
        this.f31060b = Math.max(0L, j11);
        this.f31061c = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f31061c == dVar.f31061c && this.f31060b == dVar.f31060b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f31060b) + (Boolean.hashCode(this.f31061c) * 31);
    }

    public final String toString() {
        Object[] objArr = {Long.valueOf(this.f31060b), Boolean.valueOf(this.f31061c)};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        f.v(d.class, sb2, "[");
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
