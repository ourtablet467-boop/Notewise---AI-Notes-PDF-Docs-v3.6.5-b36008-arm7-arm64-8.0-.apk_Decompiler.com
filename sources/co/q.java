package co;

import bo.n0;
import io.realm.internal.b0;
import io.realm.l1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class q extends l1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f4445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f4448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f4449i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f4450j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f4451l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f4452m;

    /* JADX WARN: Multi-variable type inference failed */
    public q() {
        if (this instanceof b0) {
            ((b0) this).a();
        }
    }

    public void A(long j11) {
        this.k = j11;
    }

    public void B(String str) {
        this.f4444d = str;
    }

    public void C(double d11) {
        this.f4448h = d11;
    }

    public void D(String str) {
        this.f4443c = str;
    }

    public void E(byte[] bArr) {
        this.f4449i = bArr;
    }

    public void F(long j11) {
        this.f4452m = j11;
    }

    public void G(String str) {
        this.f4445e = str;
    }

    public final void H(n0 n0Var) {
        E(n0Var.toByteArray());
    }

    public final double h() {
        double dQ = q();
        return dQ == 0.0d ? o() : dQ;
    }

    public final n0 i() {
        if (s() == null || s().length == 0) {
            return n0.p();
        }
        try {
            return n0.w(s());
        } catch (Throwable unused) {
            return n0.p();
        }
    }

    public String j() {
        return this.f4442b;
    }

    public long k() {
        return this.f4450j;
    }

    public boolean l() {
        return this.f4447g;
    }

    public boolean m() {
        return this.f4446f;
    }

    public long n() {
        return this.f4451l;
    }

    public long o() {
        return this.k;
    }

    public String p() {
        return this.f4444d;
    }

    public double q() {
        return this.f4448h;
    }

    public String r() {
        return this.f4443c;
    }

    public byte[] s() {
        return this.f4449i;
    }

    public long t() {
        return this.f4452m;
    }

    public String u() {
        return this.f4445e;
    }

    public void v(String str) {
        this.f4442b = str;
    }

    public void w(long j11) {
        this.f4450j = j11;
    }

    public void x(boolean z5) {
        this.f4447g = z5;
    }

    public void y(boolean z5) {
        this.f4446f = z5;
    }

    public void z(long j11) {
        this.f4451l = j11;
    }
}
