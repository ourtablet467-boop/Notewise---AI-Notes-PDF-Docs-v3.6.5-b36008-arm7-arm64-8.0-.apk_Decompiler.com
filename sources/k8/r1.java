package k8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f26082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f26083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f26084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f26085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f26086e = false;

    public r1(float f10, float f11, float f12, float f13) {
        this.f26084c = 0.0f;
        this.f26085d = 0.0f;
        this.f26082a = f10;
        this.f26083b = f11;
        double dSqrt = Math.sqrt((f13 * f13) + (f12 * f12));
        if (dSqrt != 0.0d) {
            this.f26084c = (float) (((double) f12) / dSqrt);
            this.f26085d = (float) (((double) f13) / dSqrt);
        }
    }

    public final void a(float f10, float f11) {
        float f12 = f10 - this.f26082a;
        float f13 = f11 - this.f26083b;
        double dSqrt = Math.sqrt((f13 * f13) + (f12 * f12));
        if (dSqrt != 0.0d) {
            f12 = (float) (((double) f12) / dSqrt);
            f13 = (float) (((double) f13) / dSqrt);
        }
        float f14 = this.f26084c;
        if (f12 != (-f14) || f13 != (-this.f26085d)) {
            this.f26084c = f14 + f12;
            this.f26085d += f13;
        } else {
            this.f26086e = true;
            this.f26084c = -f13;
            this.f26085d = f12;
        }
    }

    public final void b(r1 r1Var) {
        float f10 = r1Var.f26084c;
        float f11 = this.f26084c;
        if (f10 == (-f11)) {
            float f12 = r1Var.f26085d;
            if (f12 == (-this.f26085d)) {
                this.f26086e = true;
                this.f26084c = -f12;
                this.f26085d = r1Var.f26084c;
                return;
            }
        }
        this.f26084c = f11 + f10;
        this.f26085d += r1Var.f26085d;
    }

    public final String toString() {
        return "(" + this.f26082a + "," + this.f26083b + " " + this.f26084c + "," + this.f26085d + ")";
    }
}
