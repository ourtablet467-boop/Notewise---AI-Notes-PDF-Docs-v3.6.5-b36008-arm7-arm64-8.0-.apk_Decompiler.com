package k2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f25685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f25686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f25687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f25688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25689e;

    static {
        new x().a();
        n2.d0.F(0);
        n2.d0.F(1);
        n2.d0.F(2);
        n2.d0.F(3);
        n2.d0.F(4);
    }

    public y(x xVar) {
        long j11 = xVar.f25658a;
        long j12 = xVar.f25659b;
        long j13 = xVar.f25660c;
        float f10 = xVar.f25661d;
        float f11 = xVar.f25662e;
        this.f25685a = j11;
        this.f25686b = j12;
        this.f25687c = j13;
        this.f25688d = f10;
        this.f25689e = f11;
    }

    public final x a() {
        x xVar = new x();
        xVar.f25658a = this.f25685a;
        xVar.f25659b = this.f25686b;
        xVar.f25660c = this.f25687c;
        xVar.f25661d = this.f25688d;
        xVar.f25662e = this.f25689e;
        return xVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f25685a == yVar.f25685a && this.f25686b == yVar.f25686b && this.f25687c == yVar.f25687c && this.f25688d == yVar.f25688d && this.f25689e == yVar.f25689e;
    }

    public final int hashCode() {
        long j11 = this.f25685a;
        long j12 = this.f25686b;
        int i11 = ((((int) (j11 ^ (j11 >>> 32))) * 31) + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.f25687c;
        int i12 = (i11 + ((int) ((j13 >>> 32) ^ j13))) * 31;
        float f10 = this.f25688d;
        int iFloatToIntBits = 0;
        int iFloatToIntBits2 = (i12 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        float f11 = this.f25689e;
        if (f11 != 0.0f) {
            iFloatToIntBits = Float.floatToIntBits(f11);
        }
        return iFloatToIntBits2 + iFloatToIntBits;
    }
}
