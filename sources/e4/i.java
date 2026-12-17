package e4;

import j3.g0;
import j3.o;
import ko.q;
import n2.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g0 f17740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f17741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f17742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f17743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17747i;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f17749l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f17750m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f17739a = new e();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public q f17748j = new q(13, false);

    public void a(long j11) {
        this.f17745g = j11;
    }

    public abstract long b(r rVar);

    public abstract boolean c(r rVar, long j11, q qVar);

    public void d(boolean z5) {
        if (z5) {
            this.f17748j = new q(13, false);
            this.f17744f = 0L;
            this.f17746h = 0;
        } else {
            this.f17746h = 1;
        }
        this.f17743e = -1L;
        this.f17745g = 0L;
    }
}
