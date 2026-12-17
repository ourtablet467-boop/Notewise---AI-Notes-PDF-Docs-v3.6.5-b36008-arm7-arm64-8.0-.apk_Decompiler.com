package h3;

import android.util.Range;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f21717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f21718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f21719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Range f21720d;

    public z() {
        Range range = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) 1.0f)));
        this.f21720d = range;
        this.f21719c = ((Double) range.getUpper()).doubleValue();
        this.f21717a = -9223372036854775807L;
        this.f21718b = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    public final void a(long j11, long j12) {
        double dDoubleValue;
        boolean z5 = false;
        tc.b.e(j11 != -9223372036854775807L);
        if (j12 != -9223372036854775807L) {
            z5 = true;
        }
        tc.b.e(z5);
        long j13 = this.f21717a;
        if (j13 != -9223372036854775807L) {
            long j14 = this.f21718b;
            if (j14 == -9223372036854775807L || j11 == j13) {
                dDoubleValue = ((Double) this.f21720d.getUpper()).doubleValue();
            } else {
                dDoubleValue = (j12 - j14) / (j11 - j13);
            }
        } else {
            dDoubleValue = ((Double) this.f21720d.getUpper()).doubleValue();
        }
        this.f21719c = (((Double) this.f21720d.clamp(Double.valueOf(dDoubleValue))).doubleValue() * 0.20000000298023224d) + (this.f21719c * 0.800000011920929d);
        this.f21717a = j11;
        this.f21718b = j12;
    }

    public final void b() {
        this.f21719c = ((Double) this.f21720d.getUpper()).doubleValue();
        this.f21717a = -9223372036854775807L;
        this.f21718b = -9223372036854775807L;
    }

    public final void c(float f10) {
        tc.b.e(f10 > 0.0f);
        this.f21720d = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f10)));
        b();
    }
}
