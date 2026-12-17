package x60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f45095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f45096b;

    public e(double d11, double d12) {
        this.f45095a = d11;
        this.f45096b = d12;
    }

    public final Object clone() {
        return new e(this.f45095a, this.f45096b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f45095a == eVar.f45095a && this.f45096b == eVar.f45096b;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f45096b);
        int i11 = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f45095a);
        return (i11 * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    public final String toString() {
        return ((int) this.f45095a) + "x" + ((int) this.f45096b);
    }
}
