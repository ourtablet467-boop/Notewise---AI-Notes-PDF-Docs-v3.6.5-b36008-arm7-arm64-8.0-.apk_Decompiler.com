package co;

import bo.y;
import bo.z;
import com.google.protobuf.InvalidProtocolBufferException;
import io.realm.internal.b0;
import io.realm.l1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class k extends l1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f4389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f4391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f4392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4393i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f4394j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f4395l;

    /* JADX WARN: Multi-variable type inference failed */
    public k() {
        if (this instanceof b0) {
            ((b0) this).a();
        }
        y(0L);
        A(0L);
        E(0);
    }

    public void A(long j11) {
        this.f4390f = j11;
    }

    public void B(String str) {
        this.f4387c = str;
    }

    public void C(String str) {
        this.f4388d = str;
    }

    public void D(String str) {
        this.f4394j = str;
    }

    public void E(int i11) {
        this.k = i11;
    }

    public final y h() {
        try {
            return y.Z(k());
        } catch (InvalidProtocolBufferException unused) {
            return y.A();
        }
    }

    public final z i() {
        return z.a(l());
    }

    public String j() {
        return this.f4386b;
    }

    public byte[] k() {
        return this.f4392h;
    }

    public int l() {
        return this.f4393i;
    }

    public String m() {
        return this.f4395l;
    }

    public long n() {
        return this.f4389e;
    }

    public long o() {
        return this.f4391g;
    }

    public long p() {
        return this.f4390f;
    }

    public String q() {
        return this.f4387c;
    }

    public String r() {
        return this.f4388d;
    }

    public String s() {
        return this.f4394j;
    }

    public int t() {
        return this.k;
    }

    public void u(String str) {
        this.f4386b = str;
    }

    public void v(byte[] bArr) {
        this.f4392h = bArr;
    }

    public void w(int i11) {
        this.f4393i = i11;
    }

    public void x(String str) {
        this.f4395l = str;
    }

    public void y(long j11) {
        this.f4389e = j11;
    }

    public void z(long j11) {
        this.f4391g = j11;
    }
}
