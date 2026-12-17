package b3;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class w extends n1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f2331l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k2.s0 f2332m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final k2.r0 f2333n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public u f2334o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public t f2335p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2336q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2337r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2338s;

    public w(a aVar, boolean z5) {
        super(aVar);
        this.f2331l = z5 && aVar.h();
        this.f2332m = new k2.s0();
        this.f2333n = new k2.r0();
        k2.t0 t0VarF = aVar.f();
        if (t0VarF == null) {
            this.f2334o = new u(new v(aVar.g()), k2.s0.f25604q, u.f2297e);
        } else {
            this.f2334o = new u(t0VarF, null, null);
            this.f2338s = true;
        }
    }

    @Override // b3.n1
    public final void A() {
        if (!this.f2331l) {
            this.f2336q = true;
            z();
        }
    }

    @Override // b3.a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final t a(b0 b0Var, ko.k0 k0Var, long j11) {
        t tVar = new t(b0Var, k0Var, j11);
        tc.b.q(tVar.f2291e == null);
        tVar.f2291e = this.k;
        if (!this.f2337r) {
            this.f2335p = tVar;
            if (!this.f2336q) {
                this.f2336q = true;
                z();
            }
            return tVar;
        }
        Object obj = b0Var.f2103a;
        if (this.f2334o.f2299d != null && obj.equals(u.f2297e)) {
            obj = this.f2334o.f2299d;
        }
        tVar.a(b0Var.a(obj));
        return tVar;
    }

    public final boolean C(long j11) {
        t tVar = this.f2335p;
        int iB = this.f2334o.b(tVar.f2288b.f2103a);
        if (iB == -1) {
            return false;
        }
        u uVar = this.f2334o;
        k2.r0 r0Var = this.f2333n;
        uVar.f(iB, r0Var, false);
        long j12 = r0Var.f25575d;
        if (j12 != -9223372036854775807L && j11 >= j12) {
            j11 = Math.max(0L, j12 - 1);
        }
        tVar.f2294h = j11;
        return true;
    }

    @Override // b3.a
    public final void m(z zVar) {
        t tVar = (t) zVar;
        if (tVar.f2292f != null) {
            a aVar = tVar.f2291e;
            aVar.getClass();
            aVar.m(tVar.f2292f);
        }
        if (zVar == this.f2335p) {
            this.f2335p = null;
        }
    }

    @Override // b3.j, b3.a
    public final void o() {
        this.f2337r = false;
        this.f2336q = false;
        super.o();
    }

    @Override // b3.n1, b3.a
    public final void r(k2.c0 c0Var) {
        if (this.f2338s) {
            u uVar = this.f2334o;
            k2.t0 t0Var = uVar.f2263b;
            this.f2334o = new u(t0Var instanceof l1 ? new l1(((l1) t0Var).f2263b, c0Var) : new l1(t0Var, c0Var), uVar.f2298c, uVar.f2299d);
        } else {
            this.f2334o = new u(new v(c0Var), k2.s0.f25604q, u.f2297e);
        }
        this.k.r(c0Var);
    }

    @Override // b3.n1
    public final b0 x(b0 b0Var) {
        Object obj = b0Var.f2103a;
        Object obj2 = this.f2334o.f2299d;
        if (obj2 != null && obj2.equals(obj)) {
            obj = u.f2297e;
        }
        return b0Var.a(obj);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x009c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0111  */
    @Override // b3.n1
    public final void y(k2.t0 t0Var) {
        long j11;
        u uVar;
        b0 b0VarA;
        u uVar2;
        if (this.f2337r) {
            u uVar3 = this.f2334o;
            this.f2334o = new u(t0Var, uVar3.f2298c, uVar3.f2299d);
            t tVar = this.f2335p;
            if (tVar != null) {
                C(tVar.f2294h);
            }
            b0VarA = null;
        } else if (t0Var.p()) {
            if (this.f2338s) {
                u uVar4 = this.f2334o;
                uVar2 = new u(t0Var, uVar4.f2298c, uVar4.f2299d);
            } else {
                uVar2 = new u(t0Var, k2.s0.f25604q, u.f2297e);
            }
            this.f2334o = uVar2;
            b0VarA = null;
        } else {
            k2.s0 s0Var = this.f2332m;
            t0Var.n(0, s0Var);
            long j12 = s0Var.f25616l;
            Object obj = s0Var.f25606a;
            t tVar2 = this.f2335p;
            if (tVar2 != null) {
                long j13 = tVar2.f2289c;
                u uVar5 = this.f2334o;
                Object obj2 = tVar2.f2288b.f2103a;
                k2.r0 r0Var = this.f2333n;
                uVar5.g(obj2, r0Var);
                long j14 = r0Var.f25576e + j13;
                this.f2334o.m(0, s0Var, 0L);
                if (j14 != s0Var.f25616l) {
                    j11 = j14;
                } else {
                    j11 = j12;
                }
            } else {
                j11 = j12;
            }
            Pair pairI = t0Var.i(this.f2332m, this.f2333n, 0, j11);
            Object obj3 = pairI.first;
            long jLongValue = ((Long) pairI.second).longValue();
            if (this.f2338s) {
                u uVar6 = this.f2334o;
                uVar = new u(t0Var, uVar6.f2298c, uVar6.f2299d);
            } else {
                uVar = new u(t0Var, obj, obj3);
            }
            this.f2334o = uVar;
            t tVar3 = this.f2335p;
            if (tVar3 == null || !C(jLongValue)) {
                b0VarA = null;
            } else {
                b0 b0Var = tVar3.f2288b;
                Object obj4 = b0Var.f2103a;
                if (this.f2334o.f2299d != null && obj4.equals(u.f2297e)) {
                    obj4 = this.f2334o.f2299d;
                }
                b0VarA = b0Var.a(obj4);
            }
        }
        this.f2338s = true;
        this.f2337r = true;
        l(this.f2334o);
        if (b0VarA != null) {
            t tVar4 = this.f2335p;
            tVar4.getClass();
            tVar4.a(b0VarA);
        }
    }
}
