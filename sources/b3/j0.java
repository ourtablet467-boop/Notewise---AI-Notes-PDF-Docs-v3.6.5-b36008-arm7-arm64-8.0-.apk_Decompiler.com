package b3;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements e3.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e3.p f2202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k2.u0 f2203b;

    public j0(e3.p pVar, k2.u0 u0Var) {
        this.f2202a = pVar;
        this.f2203b = u0Var;
    }

    @Override // e3.p
    public final boolean a(long j11, c3.f fVar, List list) {
        return this.f2202a.a(j11, fVar, list);
    }

    @Override // e3.p
    public final boolean b(int i11, long j11) {
        return this.f2202a.b(i11, j11);
    }

    @Override // e3.p
    public final k2.u0 c() {
        return this.f2203b;
    }

    @Override // e3.p
    public final int d() {
        return this.f2202a.d();
    }

    @Override // e3.p
    public final void e(boolean z5) {
        this.f2202a.e(z5);
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof j0)) {
            return this.f2203b.equals(((j0) obj).f2203b);
        }
        return false;
    }

    @Override // e3.p
    public final k2.t f(int i11) {
        return this.f2203b.f25652d[this.f2202a.h(i11)];
    }

    @Override // e3.p
    public final void g() {
        this.f2202a.g();
    }

    @Override // e3.p
    public final int h(int i11) {
        return this.f2202a.h(i11);
    }

    public final int hashCode() {
        return this.f2203b.hashCode() + (this.f2202a.hashCode() * 31);
    }

    @Override // e3.p
    public final int i(long j11, List list) {
        return this.f2202a.i(j11, list);
    }

    @Override // e3.p
    public final void j() {
        this.f2202a.j();
    }

    @Override // e3.p
    public final void k(long j11, long j12, long j13, List list, c3.l[] lVarArr) {
        this.f2202a.k(j11, j12, j13, list, lVarArr);
    }

    @Override // e3.p
    public final int l() {
        return this.f2202a.l();
    }

    @Override // e3.p
    public final int length() {
        return this.f2202a.length();
    }

    @Override // e3.p
    public final int m(k2.t tVar) {
        int i11 = 0;
        while (true) {
            k2.t[] tVarArr = this.f2203b.f25652d;
            if (i11 >= tVarArr.length) {
                i11 = -1;
                break;
            }
            if (tVar == tVarArr[i11]) {
                break;
            }
            i11++;
        }
        return this.f2202a.u(i11);
    }

    @Override // e3.p
    public final k2.t n() {
        return this.f2203b.f25652d[this.f2202a.l()];
    }

    @Override // e3.p
    public final int o() {
        return this.f2202a.o();
    }

    @Override // e3.p
    public final boolean p(int i11, long j11) {
        return this.f2202a.p(i11, j11);
    }

    @Override // e3.p
    public final void q(float f10) {
        this.f2202a.q(f10);
    }

    @Override // e3.p
    public final Object r() {
        return this.f2202a.r();
    }

    @Override // e3.p
    public final void s() {
        this.f2202a.s();
    }

    @Override // e3.p
    public final void t() {
        this.f2202a.t();
    }

    @Override // e3.p
    public final int u(int i11) {
        return this.f2202a.u(i11);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j0) {
            return this.f2202a.equals(((j0) obj).f2202a);
        }
        return false;
    }
}
