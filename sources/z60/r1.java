package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class r1 extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f47675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f47676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f47677g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f47678h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f47679i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f47680j;

    public r1(int i11, float f10, float f11, int i12, float f12, int i13) {
        this.f47675e = i11;
        this.f47676f = i12;
        this.f47677g = i13;
        this.f47678h = f10;
        this.f47679i = f11;
        this.f47680j = f12;
    }

    @Override // z60.d
    public final h d(a2 a2Var) {
        return new k0(y1.h(this.f47676f, a2Var) * this.f47679i, y1.h(this.f47675e, a2Var) * this.f47678h, y1.h(this.f47677g, a2Var) * this.f47680j);
    }
}
