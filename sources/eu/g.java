package eu;

import android.graphics.PointF;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends k2.a implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f18305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f18306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PointF f18307e;

    public g(String str, f fVar, double d11, PointF pointF) {
        this.f18304b = str;
        this.f18305c = fVar;
        this.f18306d = d11;
        this.f18307e = pointF;
    }

    public static g m0(String str) {
        return new g(str, f.f18300b, 1024.0d, new PointF());
    }

    public static g n0(String str, double d11) {
        return new g(str, f.f18302d, d11, new PointF());
    }

    public static g o0(String str, double d11) {
        return new g(str, f.f18300b, d11, new PointF());
    }

    public static g p0(String str) {
        return new g(str, f.f18300b, 2048.0d, new PointF());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Double.compare(this.f18306d, ((g) obj).f18306d);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f18306d == gVar.f18306d && Objects.equals(this.f18304b, gVar.f18304b) && Objects.equals(this.f18305c, gVar.f18305c) && Objects.equals(this.f18307e, gVar.f18307e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f18307e) + ((Objects.hashCode(this.f18305c) + a2.b.b(Double.hashCode(this.f18306d) * 31, 31, this.f18304b)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f18304b, this.f18305c, Double.valueOf(this.f18306d), this.f18307e};
        String[] strArrSplit = "b;c;d;e".length() == 0 ? new String[0] : "b;c;d;e".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(g.class, sb2, "[");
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
