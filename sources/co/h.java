package co;

import cy.k5;
import io.realm.internal.b0;
import io.realm.l1;
import na.pd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class h extends l1 implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f4356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f4357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f4358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4359i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f4360j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4361l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4362m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f4363n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4364o;

    /* JADX WARN: Multi-variable type inference failed */
    public h() {
        if (this instanceof b0) {
            ((b0) this).a();
        }
    }

    public void A(boolean z5) {
        this.f4364o = z5;
    }

    public void B(boolean z5) {
        this.f4361l = z5;
    }

    public void C(boolean z5) {
        this.f4362m = z5;
    }

    public void D(long j11) {
        this.f4360j = j11;
    }

    public void E(long j11) {
        this.f4359i = j11;
    }

    public void F(String str) {
        this.f4354d = str;
    }

    public void G(double d11) {
        this.f4356f = d11;
    }

    public void H(String str) {
        this.f4353c = str;
    }

    public void I(byte[] bArr) {
        this.f4358h = bArr;
    }

    public void J(int i11) {
        this.f4355e = i11;
    }

    public void K(byte[] bArr) {
        this.f4357g = bArr;
    }

    public void L(long j11) {
        this.k = j11;
    }

    public final void M(bo.n nVar) {
        I(nVar.toByteArray());
        A(nVar.q().Z());
    }

    public final void N(k5 k5Var) {
        if (k5Var == null) {
            K(null);
        } else {
            K(k5Var.toByteArray());
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Double.compare(h(), ((h) obj).h());
    }

    public final double h() {
        return pd.b(s(), v());
    }

    public final bo.n i() {
        try {
            try {
                return bo.n.s(u());
            } catch (Throwable unused) {
                bo.m mVarR = bo.n.r();
                mVarR.n(iz.d.d());
                return (bo.n) mVarR.m19build();
            }
        } catch (Throwable unused2) {
            bo.m mVarR2 = bo.n.r();
            mVarR2.n(iz.d.d());
            return (bo.n) mVarR2.m19build();
        }
    }

    public final k5 j() {
        if (w() == null || w().length == 0) {
            return null;
        }
        try {
            return k5.q(w());
        } catch (Throwable unused) {
            return null;
        }
    }

    public String k() {
        return this.f4352b;
    }

    public long l() {
        return this.f4363n;
    }

    public boolean m() {
        return this.f4364o;
    }

    public boolean n() {
        return this.f4361l;
    }

    public boolean o() {
        return this.f4362m;
    }

    public long p() {
        return this.f4360j;
    }

    public long q() {
        return this.f4359i;
    }

    public String r() {
        return this.f4354d;
    }

    public double s() {
        return this.f4356f;
    }

    public String t() {
        return this.f4353c;
    }

    public byte[] u() {
        return this.f4358h;
    }

    public int v() {
        return this.f4355e;
    }

    public byte[] w() {
        return this.f4357g;
    }

    public long x() {
        return this.k;
    }

    public void y(String str) {
        this.f4352b = str;
    }

    public void z(long j11) {
        this.f4363n = j11;
    }
}
