package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class s1 extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f47693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f47694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f47695g;

    public s1(d dVar, double d11, double d12) {
        this.f47476b = dVar.f47476b;
        this.f47693e = dVar;
        this.f47694f = d11;
        this.f47695g = d12;
    }

    @Override // z60.d
    public h d(a2 a2Var) {
        return new t1(this.f47693e.d(a2Var), this.f47694f, this.f47695g);
    }

    @Override // z60.d
    public final int e() {
        return this.f47693e.e();
    }

    @Override // z60.d
    public final int f() {
        return this.f47693e.f();
    }
}
