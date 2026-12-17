package r2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f37306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f37307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f37308c = -9223372036854775807L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f37309d = -9223372036854775807L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f37311f = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f37312g = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f37315j = 0.97f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f37314i = 1.03f;
    public float k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f37316l = -9223372036854775807L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f37310e = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f37313h = -9223372036854775807L;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f37317m = -9223372036854775807L;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f37318n = -9223372036854775807L;

    public f(long j11, long j12) {
        this.f37306a = j11;
        this.f37307b = j12;
    }

    public final void a() {
        long j11;
        long j12 = this.f37308c;
        if (j12 != -9223372036854775807L) {
            j11 = this.f37309d;
            if (j11 == -9223372036854775807L) {
                long j13 = this.f37311f;
                if (j13 != -9223372036854775807L && j12 < j13) {
                    j12 = j13;
                }
                j11 = this.f37312g;
                if (j11 == -9223372036854775807L || j12 <= j11) {
                    j11 = j12;
                }
            }
        } else {
            j11 = -9223372036854775807L;
        }
        if (this.f37310e == j11) {
            return;
        }
        this.f37310e = j11;
        this.f37313h = j11;
        this.f37317m = -9223372036854775807L;
        this.f37318n = -9223372036854775807L;
        this.f37316l = -9223372036854775807L;
    }
}
