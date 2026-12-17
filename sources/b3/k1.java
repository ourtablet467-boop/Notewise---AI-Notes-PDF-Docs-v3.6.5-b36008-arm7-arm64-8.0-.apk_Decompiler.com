package b3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k1 implements z, y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f2217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y f2219d;

    public k1(z zVar, long j11) {
        this.f2217b = zVar;
        this.f2218c = j11;
    }

    @Override // b3.z
    public final long b(long j11, r2.g1 g1Var) {
        long j12 = this.f2218c;
        return this.f2217b.b(j11 - j12, g1Var) + j12;
    }

    @Override // b3.y
    public final void c(z zVar) {
        y yVar = this.f2219d;
        yVar.getClass();
        yVar.c(this);
    }

    @Override // b3.e1
    public final void d(f1 f1Var) {
        y yVar = this.f2219d;
        yVar.getClass();
        yVar.d(this);
    }

    @Override // b3.f1
    public final long f() {
        long jF = this.f2217b.f();
        if (jF == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jF + this.f2218c;
    }

    @Override // b3.z
    public final void h() {
        this.f2217b.h();
    }

    @Override // b3.z
    public final long i(long j11) {
        long j12 = this.f2218c;
        return this.f2217b.i(j11 - j12) + j12;
    }

    @Override // b3.z
    public final void j(long j11) {
        this.f2217b.j(j11 - this.f2218c);
    }

    @Override // b3.f1
    public final boolean l() {
        return this.f2217b.l();
    }

    @Override // b3.z
    public final long n() {
        long jN = this.f2217b.n();
        if (jN == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jN + this.f2218c;
    }

    @Override // b3.z
    public final void p(y yVar, long j11) {
        this.f2219d = yVar;
        this.f2217b.p(this, j11 - this.f2218c);
    }

    @Override // b3.z
    public final long q(e3.p[] pVarArr, boolean[] zArr, d1[] d1VarArr, boolean[] zArr2, long j11) {
        d1[] d1VarArr2 = new d1[d1VarArr.length];
        int i11 = 0;
        while (true) {
            d1 d1Var = null;
            if (i11 >= d1VarArr.length) {
                break;
            }
            j1 j1Var = (j1) d1VarArr[i11];
            if (j1Var != null) {
                d1Var = j1Var.f2204b;
            }
            d1VarArr2[i11] = d1Var;
            i11++;
        }
        z zVar = this.f2217b;
        long j12 = this.f2218c;
        long jQ = zVar.q(pVarArr, zArr, d1VarArr2, zArr2, j11 - j12);
        for (int i12 = 0; i12 < d1VarArr.length; i12++) {
            d1 d1Var2 = d1VarArr2[i12];
            if (d1Var2 == null) {
                d1VarArr[i12] = null;
            } else {
                d1 d1Var3 = d1VarArr[i12];
                if (d1Var3 == null || ((j1) d1Var3).f2204b != d1Var2) {
                    d1VarArr[i12] = new j1(d1Var2, j12);
                }
            }
        }
        return jQ + j12;
    }

    @Override // b3.f1
    public final boolean r(r2.j0 j0Var) {
        r2.i0 i0Var = new r2.i0();
        long j11 = j0Var.f37423a;
        i0Var.f37396b = j0Var.f37424b;
        i0Var.f37397c = j0Var.f37425c;
        i0Var.f37395a = j11 - this.f2218c;
        return this.f2217b.r(new r2.j0(i0Var));
    }

    @Override // b3.z
    public final m1 s() {
        return this.f2217b.s();
    }

    @Override // b3.f1
    public final long t() {
        long jT = this.f2217b.t();
        if (jT == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jT + this.f2218c;
    }

    @Override // b3.f1
    public final void x(long j11) {
        this.f2217b.x(j11 - this.f2218c);
    }
}
