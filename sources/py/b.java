package py;

import android.util.Range;
import s.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends k2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Range f36019d = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f36020e = new b(0.0d, 1.0d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f36021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f36022c;

    public b(double d11, double d12) {
        this.f36021b = d11;
        this.f36022c = d12;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f36021b == bVar.f36021b && this.f36022c == bVar.f36022c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.f36022c) + (Double.hashCode(this.f36021b) * 31);
    }

    public final double m0() {
        double d11 = this.f36022c;
        if (d11 == 0.0d) {
            return 1.0d;
        }
        return ((Double) f36019d.clamp(Double.valueOf(this.f36021b / d11))).doubleValue();
    }

    public final String toString() {
        Object[] objArr = {Double.valueOf(this.f36021b), Double.valueOf(this.f36022c)};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        f.v(b.class, sb2, "[");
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
