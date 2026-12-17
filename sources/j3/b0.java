package j3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b0 implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o f24567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g0 f24568g;

    public b0(int i11, int i12, String str) {
        this.f24562a = i11;
        this.f24563b = i12;
        this.f24564c = str;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // j3.m
    public final int a(n nVar, q qVar) {
        int i11 = this.f24566e;
        if (i11 != 1) {
            if (i11 == 2) {
                return -1;
            }
            throw new IllegalStateException();
        }
        g0 g0Var = this.f24568g;
        g0Var.getClass();
        int iF = g0Var.f(nVar, 1024, true);
        if (iF != -1) {
            this.f24565d += iF;
            return 0;
        }
        this.f24566e = 2;
        this.f24568g.a(0L, 1, this.f24565d, 0, null);
        this.f24565d = 0;
        return 0;
    }

    @Override // j3.m
    public final void b(o oVar) {
        this.f24567f = oVar;
        g0 g0VarU = oVar.u(1024, 4);
        this.f24568g = g0VarU;
        k2.s sVar = new k2.s();
        String str = this.f24564c;
        sVar.f25590m = k2.i0.o(str);
        sVar.f25591n = k2.i0.o(str);
        a2.b.r(sVar, g0VarU);
        this.f24567f.o();
        this.f24567f.g(new c0());
        this.f24566e = 1;
    }

    @Override // j3.m
    public final void c(long j11, long j12) {
        if (j11 == 0 || this.f24566e == 1) {
            this.f24566e = 1;
            this.f24565d = 0;
        }
    }

    @Override // j3.m
    public final boolean d(n nVar) {
        int i11 = this.f24563b;
        int i12 = this.f24562a;
        tc.b.q((i12 == -1 || i11 == -1) ? false : true);
        n2.r rVar = new n2.r(i11);
        ((j) nVar).h(rVar.f29710a, 0, i11, false);
        return rVar.G() == i12;
    }

    @Override // j3.m
    public final void release() {
    }
}
