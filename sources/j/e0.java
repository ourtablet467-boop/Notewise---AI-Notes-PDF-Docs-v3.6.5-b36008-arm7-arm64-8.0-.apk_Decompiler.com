package j;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static e0 f24264d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f24265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f24266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24267c;

    public final void a(double d11, double d12, long j11) {
        float f10 = (j11 - 946728000000L) / 8.64E7f;
        float f11 = (0.01720197f * f10) + 6.24006f;
        double d13 = f11;
        double dSin = (Math.sin(f11 * 3.0f) * 5.236000106378924E-6d) + (Math.sin(2.0f * f11) * 3.4906598739326E-4d) + (Math.sin(d13) * 0.03341960161924362d) + d13 + 1.796593063d + 3.141592653589793d;
        double d14 = (-d12) / 360.0d;
        double dSin2 = (Math.sin(2.0d * dSin) * (-0.0069d)) + (Math.sin(d13) * 0.0053d) + ((double) (Math.round(((double) (f10 - 9.0E-4f)) - d14) + 9.0E-4f)) + d14;
        double dAsin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(dSin));
        double d15 = 0.01745329238474369d * d11;
        double dSin3 = (Math.sin(-0.10471975803375244d) - (Math.sin(dAsin) * Math.sin(d15))) / (Math.cos(dAsin) * Math.cos(d15));
        if (dSin3 >= 1.0d) {
            this.f24267c = 1;
            this.f24265a = -1L;
            this.f24266b = -1L;
        } else {
            if (dSin3 <= -1.0d) {
                this.f24267c = 0;
                this.f24265a = -1L;
                this.f24266b = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin3) / 6.283185307179586d);
            this.f24265a = Math.round((dSin2 + dAcos) * 8.64E7d) + 946728000000L;
            long jRound = Math.round((dSin2 - dAcos) * 8.64E7d) + 946728000000L;
            this.f24266b = jRound;
            if (jRound >= j11 || this.f24265a <= j11) {
                this.f24267c = 1;
            } else {
                this.f24267c = 0;
            }
        }
    }
}
