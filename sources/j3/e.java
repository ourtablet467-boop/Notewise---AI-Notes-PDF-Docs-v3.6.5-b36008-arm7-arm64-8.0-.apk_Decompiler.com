package j3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f24589d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f24590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f24591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f24592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f24593h;

    public e(long j11, long j12, long j13, long j14, long j15, long j16) {
        this.f24586a = j11;
        this.f24587b = j12;
        this.f24590e = j13;
        this.f24591f = j14;
        this.f24592g = j15;
        this.f24588c = j16;
        this.f24593h = a(j12, 0L, j13, j14, j15, j16);
    }

    public static long a(long j11, long j12, long j13, long j14, long j15, long j16) {
        if (j14 + 1 >= j15 || j12 + 1 >= j13) {
            return j14;
        }
        long j17 = (long) ((j11 - j12) * ((j15 - j14) / (j13 - j12)));
        return n2.d0.i(((j17 + j14) - j16) - (j17 / 20), j14, j15 - 1);
    }
}
