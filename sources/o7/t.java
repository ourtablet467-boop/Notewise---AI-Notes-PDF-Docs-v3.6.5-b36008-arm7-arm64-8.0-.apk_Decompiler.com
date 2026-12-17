package o7;

import es.wMBu.UeRcSHE;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class t implements y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f31761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f31762e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m7.e f31763f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f31764g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f31765h;

    public t(y yVar, boolean z5, boolean z11, m7.e eVar, s sVar) {
        i8.f.c(yVar, "Argument must not be null");
        this.f31761d = yVar;
        this.f31759b = z5;
        this.f31760c = z11;
        this.f31763f = eVar;
        i8.f.c(sVar, "Argument must not be null");
        this.f31762e = sVar;
    }

    public final synchronized void a() {
        if (this.f31765h) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f31764g++;
    }

    @Override // o7.y
    public final synchronized void b() {
        if (this.f31764g > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f31765h) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f31765h = true;
        if (this.f31760c) {
            this.f31761d.b();
        }
    }

    @Override // o7.y
    public final int c() {
        return this.f31761d.c();
    }

    public final void d() {
        boolean z5;
        synchronized (this) {
            int i11 = this.f31764g;
            if (i11 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z5 = true;
            int i12 = i11 - 1;
            this.f31764g = i12;
            if (i12 != 0) {
                z5 = false;
            }
        }
        if (z5) {
            ((l) this.f31762e).d(this.f31763f, this);
        }
    }

    @Override // o7.y
    public final Class e() {
        return this.f31761d.e();
    }

    @Override // o7.y
    public final Object get() {
        return this.f31761d.get();
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f31759b + UeRcSHE.WIUouNFF + this.f31762e + ", key=" + this.f31763f + ", acquired=" + this.f31764g + ", isRecycled=" + this.f31765h + ", resource=" + this.f31761d + '}';
    }
}
