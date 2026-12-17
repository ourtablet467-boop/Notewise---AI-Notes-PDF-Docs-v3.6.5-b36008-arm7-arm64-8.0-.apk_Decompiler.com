package b3;

import na.wh;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j1 implements d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d1 f2204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2205c;

    public j1(d1 d1Var, long j11) {
        this.f2204b = d1Var;
        this.f2205c = j11;
    }

    @Override // b3.d1
    public final boolean a() {
        return this.f2204b.a();
    }

    @Override // b3.d1
    public final void c() {
        this.f2204b.c();
    }

    @Override // b3.d1
    public final int g(wh whVar, q2.d dVar, int i11) {
        int iG = this.f2204b.g(whVar, dVar, i11);
        if (iG == -4) {
            dVar.f36109h += this.f2205c;
        }
        return iG;
    }

    @Override // b3.d1
    public final int k(long j11) {
        return this.f2204b.k(j11 - this.f2205c);
    }
}
