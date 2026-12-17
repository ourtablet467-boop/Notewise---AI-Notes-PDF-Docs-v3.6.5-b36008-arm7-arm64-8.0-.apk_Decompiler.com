package r2;

import androidx.media3.exoplayer.ExoPlaybackException;
import kotlin.jvm.internal.LongCompanionObject;
import na.wh;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements z0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37228c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d1 f37230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f37231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s2.j f37232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n2.y f37233h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f37234i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b3.d1 f37235j;
    public k2.t[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f37236l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f37237m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f37239o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f37240p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b3.b0 f37242r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public e3.n f37243s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f37227b = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wh f37229d = new wh(9);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f37238n = Long.MIN_VALUE;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public k2.t0 f37241q = k2.t0.f25646a;

    public a(int i11) {
        this.f37228c = i11;
    }

    public static int c(int i11, int i12, int i13, int i14) {
        return i11 | i12 | i13 | 128 | i14;
    }

    public static boolean n(int i11, boolean z5) {
        int i12 = i11 & 7;
        return i12 == 4 || (z5 && i12 == 3);
    }

    public final void A(k2.t[] tVarArr, b3.d1 d1Var, long j11, long j12, b3.b0 b0Var) {
        tc.b.q(!this.f37239o);
        this.f37235j = d1Var;
        this.f37242r = b0Var;
        if (this.f37238n == Long.MIN_VALUE) {
            this.f37238n = j11;
        }
        this.k = tVarArr;
        this.f37236l = j12;
        w(tVarArr, j11, j12, b0Var);
    }

    public final void B(long j11, boolean z5, boolean z11) {
        this.f37239o = false;
        this.f37237m = j11;
        this.f37238n = j11;
        if (!z11) {
            b3.d1 d1Var = this.f37235j;
            d1Var.getClass();
            if (d1Var.k(j11 - this.f37236l) != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        r(j11, z5, z11);
    }

    public void C(float f10, float f11) {
    }

    public abstract int D(k2.t tVar);

    public int E() {
        return 0;
    }

    public boolean F(long j11) {
        return false;
    }

    @Override // r2.z0
    public void e(int i11, Object obj) {
    }

    public final ExoPlaybackException g(Exception exc, k2.t tVar, boolean z5, int i11) {
        int iD;
        if (tVar == null || this.f37240p) {
            iD = 4;
        } else {
            this.f37240p = true;
            try {
                iD = D(tVar) & 7;
                this.f37240p = false;
            } catch (ExoPlaybackException unused) {
                this.f37240p = false;
                iD = 4;
            } catch (Throwable th2) {
                this.f37240p = false;
                throw th2;
            }
        }
        return new ExoPlaybackException(1, exc, i11, k(), this.f37231f, tVar, tVar == null ? 4 : iD, this.f37242r, z5);
    }

    public void h() {
    }

    public long i(long j11, long j12) {
        if (this.f37234i != 1 || (!o() && !m())) {
            return 10000L;
        }
        return 1000000L;
    }

    public k0 j() {
        return null;
    }

    public abstract String k();

    public final boolean l() {
        return this.f37238n == Long.MIN_VALUE;
    }

    public abstract boolean m();

    public abstract boolean o();

    public abstract void p();

    public void q(boolean z5, boolean z11) {
    }

    public abstract void r(long j11, boolean z5, boolean z11);

    public void s() {
    }

    public void t() {
    }

    public void u() {
    }

    public void v() {
    }

    public void w(k2.t[] tVarArr, long j11, long j12, b3.b0 b0Var) {
    }

    public void x() {
    }

    public final int y(wh whVar, q2.d dVar, int i11) {
        b3.d1 d1Var = this.f37235j;
        d1Var.getClass();
        int iG = d1Var.g(whVar, dVar, i11);
        if (iG == -4) {
            if (dVar.f(4)) {
                this.f37238n = Long.MIN_VALUE;
                return this.f37239o ? -4 : -3;
            }
            long j11 = dVar.f36109h + this.f37236l;
            dVar.f36109h = j11;
            this.f37238n = Math.max(this.f37238n, j11);
            return iG;
        }
        if (iG == -5) {
            k2.t tVar = (k2.t) whVar.f30605d;
            tVar.getClass();
            long j12 = tVar.f25639t;
            if (j12 != LongCompanionObject.MAX_VALUE) {
                k2.s sVarA = tVar.a();
                sVarA.f25596s = j12 + this.f37236l;
                whVar.f30605d = new k2.t(sVarA);
            }
        }
        return iG;
    }

    public abstract void z(long j11, long j12);
}
