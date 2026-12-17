package re;

import na.fh;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f38161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f38162c;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public z(double d11, double d12) {
        if (Double.isNaN(d11) || d11 < -90.0d || d11 > 90.0d) {
            throw new IllegalArgumentException("Latitude must be in the range of [-90, 90]");
        }
        if (Double.isNaN(d12) || d12 < -180.0d || d12 > 180.0d) {
            throw new IllegalArgumentException("Longitude must be in the range of [-180, 180]");
        }
        this.f38161b = d11;
        this.f38162c = d12;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        z zVar = (z) obj;
        int iB = fh.b(this.f38161b, zVar.f38161b);
        return iB == 0 ? fh.b(this.f38162c, zVar.f38162c) : iB;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f38161b == zVar.f38161b && this.f38162c == zVar.f38162c;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f38161b);
        int i11 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f38162c);
        return (i11 * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    public final String toString() {
        return "GeoPoint { latitude=" + this.f38161b + ", longitude=" + this.f38162c + " }";
    }
}
