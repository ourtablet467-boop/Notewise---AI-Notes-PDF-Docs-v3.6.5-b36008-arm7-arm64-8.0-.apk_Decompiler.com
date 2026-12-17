package co;

import io.realm.internal.b0;
import io.realm.l1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class e extends l1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f4331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f4333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f4334h;

    /* JADX WARN: Multi-variable type inference failed */
    public e() {
        if (this instanceof b0) {
            ((b0) this).a();
        }
        r(0L);
        t(0L);
    }

    public final bo.h h() {
        try {
            return bo.h.s(l());
        } catch (Throwable unused) {
            return bo.h.p();
        }
    }

    public final double i() {
        double dN = n();
        return dN == 0.0d ? k() : dN;
    }

    public String j() {
        return this.f4328b;
    }

    public long k() {
        return this.f4332f;
    }

    public byte[] l() {
        return this.f4331e;
    }

    public long m() {
        return this.f4333g;
    }

    public double n() {
        return this.f4334h;
    }

    public String o() {
        return this.f4329c;
    }

    public String p() {
        return this.f4330d;
    }

    public void q(String str) {
        this.f4328b = str;
    }

    public void r(long j11) {
        this.f4332f = j11;
    }

    public void s(byte[] bArr) {
        this.f4331e = bArr;
    }

    public void t(long j11) {
        this.f4333g = j11;
    }

    public void u(double d11) {
        this.f4334h = d11;
    }

    public void v(String str) {
        this.f4329c = str;
    }

    public void w(String str) {
        this.f4330d = str;
    }
}
