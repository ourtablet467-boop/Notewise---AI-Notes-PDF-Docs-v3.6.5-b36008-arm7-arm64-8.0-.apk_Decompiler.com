package va;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f42810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f42811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f42812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f42813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f42814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f42815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f42816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f42817i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Long f42818j;
    public final Boolean k;

    public r(String str, String str2, long j11, long j12, long j13, long j14, long j15, Long l11, Long l12, Long l13, Boolean bool) {
        p9.e0.d(str);
        p9.e0.d(str2);
        p9.e0.b(j11 >= 0);
        p9.e0.b(j12 >= 0);
        p9.e0.b(j13 >= 0);
        p9.e0.b(j15 >= 0);
        this.f42809a = str;
        this.f42810b = str2;
        this.f42811c = j11;
        this.f42812d = j12;
        this.f42813e = j13;
        this.f42814f = j14;
        this.f42815g = j15;
        this.f42816h = l11;
        this.f42817i = l12;
        this.f42818j = l13;
        this.k = bool;
    }

    public final r a(long j11) {
        return new r(this.f42809a, this.f42810b, this.f42811c, this.f42812d, this.f42813e, j11, this.f42815g, this.f42816h, this.f42817i, this.f42818j, this.k);
    }

    public final r b(Long l11, Long l12, Boolean bool) {
        return new r(this.f42809a, this.f42810b, this.f42811c, this.f42812d, this.f42813e, this.f42814f, this.f42815g, this.f42816h, l11, l12, bool);
    }
}
