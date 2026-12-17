package y0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f45781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f45782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f45783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f45784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f45785f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f45786g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f45787h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f45788i;

    public final float a(long j11) {
        long j12 = this.f45784e;
        if (j11 < j12) {
            return 0.0f;
        }
        long j13 = this.f45786g;
        if (j13 < 0 || j11 < j13) {
            return e.b((j11 - j12) / this.f45780a, 0.0f, 1.0f) * 0.5f;
        }
        float f10 = this.f45787h;
        return (e.b((j11 - j13) / this.f45788i, 0.0f, 1.0f) * f10) + (1.0f - f10);
    }
}
