package co;

import io.realm.d1;
import io.realm.internal.b0;
import io.realm.l1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class g extends l1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f4344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f4346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f4347h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f4348i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f4349j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d1 f4350l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d1 f4351m;

    /* JADX WARN: Multi-variable type inference failed */
    public g() {
        if (this instanceof b0) {
            ((b0) this).a();
        }
        w(new d1());
        F(new d1());
    }

    public void A(String str) {
        this.f4346g = str;
    }

    public void B(byte[] bArr) {
        this.f4347h = bArr;
    }

    public void C(String str) {
        this.f4342c = str;
    }

    public void D(String str) {
        this.f4348i = str;
    }

    public void E(long j11) {
        this.f4345f = j11;
    }

    public void F(d1 d1Var) {
        this.f4351m = d1Var;
    }

    public final void G(bo.j jVar) {
        B(jVar.toByteArray());
    }

    public final bo.j h() {
        try {
            return bo.j.t(p());
        } catch (Throwable unused) {
            return bo.j.p();
        }
    }

    public String i() {
        return this.f4341b;
    }

    public long j() {
        return this.f4343d;
    }

    public d1 k() {
        return this.f4350l;
    }

    public String l() {
        return this.f4349j;
    }

    public boolean m() {
        return this.k;
    }

    public long n() {
        return this.f4344e;
    }

    public String o() {
        return this.f4346g;
    }

    public byte[] p() {
        return this.f4347h;
    }

    public String q() {
        return this.f4342c;
    }

    public String r() {
        return this.f4348i;
    }

    public long s() {
        return this.f4345f;
    }

    public d1 t() {
        return this.f4351m;
    }

    public void u(String str) {
        this.f4341b = str;
    }

    public void v(long j11) {
        this.f4343d = j11;
    }

    public void w(d1 d1Var) {
        this.f4350l = d1Var;
    }

    public void x(String str) {
        this.f4349j = str;
    }

    public void y(boolean z5) {
        this.k = z5;
    }

    public void z(long j11) {
        this.f4344e = j11;
    }
}
