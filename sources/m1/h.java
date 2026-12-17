package m1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f28253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f28254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f28255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f28256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f28257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f28258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f28259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f28260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f28261i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final kb.f f28262j;

    public h() {
        this.f28253a = Math.sqrt(1500.0d);
        this.f28254b = 0.5d;
        this.f28255c = false;
        this.f28261i = Double.MAX_VALUE;
        this.f28262j = new kb.f(1);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f28254b = f10;
        this.f28255c = false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void b(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f28253a = Math.sqrt(f10);
        this.f28255c = false;
    }

    public final kb.f c(double d11, double d12, long j11) {
        double dSin;
        double dCos;
        if (!this.f28255c) {
            if (this.f28261i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d13 = this.f28254b;
            if (d13 > 1.0d) {
                double d14 = this.f28253a;
                this.f28258f = (Math.sqrt((d13 * d13) - 1.0d) * d14) + ((-d13) * d14);
                double d15 = this.f28254b;
                double d16 = this.f28253a;
                this.f28259g = ((-d15) * d16) - (Math.sqrt((d15 * d15) - 1.0d) * d16);
            } else if (d13 >= 0.0d && d13 < 1.0d) {
                this.f28260h = Math.sqrt(1.0d - (d13 * d13)) * this.f28253a;
            }
            this.f28255c = true;
        }
        double d17 = j11 / 1000.0d;
        double d18 = d11 - this.f28261i;
        double d19 = this.f28254b;
        if (d19 > 1.0d) {
            double d21 = this.f28259g;
            double d22 = ((d21 * d18) - d12) / (d21 - this.f28258f);
            double d23 = d18 - d22;
            dSin = (Math.pow(2.718281828459045d, this.f28258f * d17) * d22) + (Math.pow(2.718281828459045d, d21 * d17) * d23);
            double d24 = this.f28259g;
            double dPow = Math.pow(2.718281828459045d, d24 * d17) * d23 * d24;
            double d25 = this.f28258f;
            dCos = (Math.pow(2.718281828459045d, d25 * d17) * d22 * d25) + dPow;
        } else if (d19 == 1.0d) {
            double d26 = this.f28253a;
            double d27 = (d26 * d18) + d12;
            double d28 = (d27 * d17) + d18;
            double dPow2 = Math.pow(2.718281828459045d, (-d26) * d17) * d28;
            double dPow3 = Math.pow(2.718281828459045d, (-this.f28253a) * d17) * d28;
            double d29 = -this.f28253a;
            dCos = (Math.pow(2.718281828459045d, d29 * d17) * d27) + (dPow3 * d29);
            dSin = dPow2;
        } else {
            double d31 = 1.0d / this.f28260h;
            double d32 = this.f28253a;
            double d33 = ((d19 * d32 * d18) + d12) * d31;
            dSin = ((Math.sin(this.f28260h * d17) * d33) + (Math.cos(this.f28260h * d17) * d18)) * Math.pow(2.718281828459045d, (-d19) * d32 * d17);
            double d34 = this.f28253a;
            double d35 = this.f28254b;
            double d36 = (-d34) * dSin * d35;
            double dPow4 = Math.pow(2.718281828459045d, (-d35) * d34 * d17);
            double d37 = this.f28260h;
            double dSin2 = Math.sin(d37 * d17) * (-d37) * d18;
            double d38 = this.f28260h;
            dCos = (((Math.cos(d38 * d17) * d33 * d38) + dSin2) * dPow4) + d36;
        }
        float f10 = (float) (dSin + this.f28261i);
        kb.f fVar = this.f28262j;
        fVar.f26239b = f10;
        fVar.f26240c = (float) dCos;
        return fVar;
    }

    public h(float f10) {
        this.f28253a = Math.sqrt(1500.0d);
        this.f28254b = 0.5d;
        this.f28255c = false;
        this.f28262j = new kb.f(1);
        this.f28261i = f10;
    }
}
