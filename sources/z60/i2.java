package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class i2 extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f47560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f47561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f47562g;

    public i2(int i11, int i12, d dVar) {
        this.f47560e = i11;
        this.f47561f = i12;
        this.f47562g = dVar;
        this.f47477c = dVar.f47477c;
    }

    @Override // z60.d
    public final h d(a2 a2Var) {
        return this.f47562g.d(a2Var);
    }

    @Override // z60.d
    public final int e() {
        return this.f47560e;
    }

    @Override // z60.d
    public final int f() {
        return this.f47561f;
    }
}
