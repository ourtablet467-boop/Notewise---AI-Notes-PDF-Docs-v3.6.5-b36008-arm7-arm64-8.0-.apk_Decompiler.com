package x60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f45093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f45094b;

    public d(double d11, double d12) {
        this.f45093a = d11;
        this.f45094b = d12;
    }

    public final Object clone() {
        return new d(this.f45093a, this.f45094b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f45093a == dVar.f45093a && this.f45094b == dVar.f45094b;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f45093a);
        int i11 = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f45094b);
        return (i11 * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    public final String toString() {
        return "{" + this.f45093a + ", " + this.f45094b + "}";
    }
}
