package oz;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends k2.a implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f33718c;

    public q(String str, double d11) {
        this.f33717b = str;
        this.f33718c = d11;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Double.compare(this.f33718c, ((q) obj).f33718c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f33718c == qVar.f33718c && Objects.equals(this.f33717b, qVar.f33717b);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f33717b) + (Double.hashCode(this.f33718c) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f33717b, Double.valueOf(this.f33718c)};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(q.class, sb2, "[");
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
