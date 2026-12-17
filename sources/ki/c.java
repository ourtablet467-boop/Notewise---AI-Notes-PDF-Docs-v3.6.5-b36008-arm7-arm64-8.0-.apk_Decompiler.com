package ki;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f26511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f26512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f26513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f26514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f26515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f26516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f26518h;

    public c(double d11, double d12, long j11, double d13, double d14, double d15, boolean z5, int i11) {
        this.f26511a = (float) d11;
        this.f26512b = (float) d12;
        this.f26513c = j11;
        this.f26514d = d13;
        this.f26515e = d14;
        this.f26516f = d15;
        this.f26517g = z5;
        this.f26518h = i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MotionPoint{x=");
        sb2.append(this.f26511a);
        sb2.append(", y=");
        sb2.append(this.f26512b);
        sb2.append(", time=");
        sb2.append(this.f26513c);
        sb2.append(", pressure=");
        sb2.append(this.f26514d);
        sb2.append(", orientation=");
        sb2.append(this.f26515e);
        sb2.append(", tilt=");
        sb2.append(this.f26516f);
        sb2.append(", isHistory=");
        sb2.append(this.f26517g);
        sb2.append(", action=");
        return k2.a.X(sb2, this.f26518h, '}');
    }
}
