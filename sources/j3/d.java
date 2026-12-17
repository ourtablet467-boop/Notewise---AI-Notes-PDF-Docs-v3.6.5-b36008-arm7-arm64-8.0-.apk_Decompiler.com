package j3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f24580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f24583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f24584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f24585f;

    public d(f fVar, long j11, long j12, long j13, long j14, long j15) {
        this.f24580a = fVar;
        this.f24581b = j11;
        this.f24582c = j12;
        this.f24583d = j13;
        this.f24584e = j14;
        this.f24585f = j15;
    }

    @Override // j3.z
    public final boolean c() {
        return true;
    }

    @Override // j3.z
    public final y e(long j11) {
        a0 a0Var = new a0(j11, e.a(this.f24580a.h(j11), 0L, this.f24582c, this.f24583d, this.f24584e, this.f24585f));
        return new y(a0Var, a0Var);
    }

    @Override // j3.z
    public final long g() {
        return this.f24581b;
    }
}
