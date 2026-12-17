package zt;

import df.f;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k2.a implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f48057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f48058d;

    public a(String str, int i11, long j11) {
        this.f48056b = str;
        this.f48057c = i11;
        this.f48058d = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f48057c == aVar.f48057c && this.f48058d == aVar.f48058d && Objects.equals(this.f48056b, aVar.f48056b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f48056b) + f.c(this.f48057c * 31, 31, this.f48058d);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public final int compareTo(a aVar) {
        int iCompare = Integer.compare(this.f48057c, aVar.f48057c);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Long.compare(this.f48058d, aVar.f48058d);
        return iCompare2 != 0 ? iCompare2 : this.f48056b.compareTo(aVar.f48056b);
    }

    public final String toString() {
        Object[] objArr = {this.f48056b, Integer.valueOf(this.f48057c), Long.valueOf(this.f48058d)};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(a.class, sb2, "[");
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
