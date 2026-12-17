package d4;

import androidx.media3.common.ParserException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f16409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n2.r f16410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n2.r f16411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16413i;

    public c(n2.r rVar, n2.r rVar2, boolean z5) throws ParserException {
        this.f16411g = rVar;
        this.f16410f = rVar2;
        this.f16409e = z5;
        rVar2.M(12);
        this.f16405a = rVar2.D();
        rVar.M(12);
        this.f16413i = rVar.D();
        boolean z11 = true;
        if (rVar.m() != 1) {
            z11 = false;
        }
        j3.a.b("first_chunk must be 1", z11);
        this.f16406b = -1;
    }

    public final boolean a() {
        int i11 = this.f16406b + 1;
        this.f16406b = i11;
        if (i11 == this.f16405a) {
            return false;
        }
        boolean z5 = this.f16409e;
        n2.r rVar = this.f16410f;
        this.f16408d = z5 ? rVar.F() : rVar.B();
        if (this.f16406b == this.f16412h) {
            n2.r rVar2 = this.f16411g;
            this.f16407c = rVar2.D();
            rVar2.N(4);
            int i12 = this.f16413i - 1;
            this.f16413i = i12;
            this.f16412h = i12 > 0 ? rVar2.D() - 1 : -1;
        }
        return true;
    }
}
