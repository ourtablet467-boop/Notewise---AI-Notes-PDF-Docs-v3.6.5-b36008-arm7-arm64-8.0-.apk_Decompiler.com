package u2;

import androidx.media3.exoplayer.source.BehindLiveWindowException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c3.e f40753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v2.m f40754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v2.b f40755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f40756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f40757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f40758f;

    public h(long j11, v2.m mVar, v2.b bVar, c3.e eVar, long j12, g gVar) {
        this.f40757e = j11;
        this.f40754b = mVar;
        this.f40755c = bVar;
        this.f40758f = j12;
        this.f40753a = eVar;
        this.f40756d = gVar;
    }

    public final h a(long j11, v2.m mVar) throws BehindLiveWindowException {
        long jR;
        long jR2;
        g gVarD = this.f40754b.d();
        g gVarD2 = mVar.d();
        if (gVarD == null) {
            return new h(j11, mVar, this.f40755c, this.f40753a, this.f40758f, gVarD);
        }
        if (!gVarD.C()) {
            return new h(j11, mVar, this.f40755c, this.f40753a, this.f40758f, gVarD2);
        }
        long jG = gVarD.G(j11);
        if (jG == 0) {
            return new h(j11, mVar, this.f40755c, this.f40753a, this.f40758f, gVarD2);
        }
        gVarD2.getClass();
        long jF = gVarD.F();
        long jA = gVarD.a(jF);
        long j12 = jG + jF;
        long j13 = j12 - 1;
        long jB = gVarD.b(j13, j11) + gVarD.a(j13);
        long jF2 = gVarD2.F();
        long jA2 = gVarD2.a(jF2);
        long j14 = this.f40758f;
        if (jB != jA2) {
            if (jB < jA2) {
                throw new BehindLiveWindowException();
            }
            if (jA2 < jA) {
                jR2 = j14 - (gVarD2.r(jA, j11) - jF);
            } else {
                jR = gVarD.r(jA2, j11) - jF2;
            }
            return new h(j11, mVar, this.f40755c, this.f40753a, jR2, gVarD2);
        }
        jR = j12 - jF2;
        jR2 = jR + j14;
        return new h(j11, mVar, this.f40755c, this.f40753a, jR2, gVarD2);
    }

    public final long b(long j11) {
        g gVar = this.f40756d;
        gVar.getClass();
        long j12 = this.f40757e;
        long jF = gVar.f(j12, j11) + this.f40758f;
        gVar.getClass();
        return (gVar.J(j12, j11) + jF) - 1;
    }

    public final long c() {
        g gVar = this.f40756d;
        gVar.getClass();
        return gVar.G(this.f40757e);
    }

    public final long d(long j11) {
        long jE = e(j11);
        g gVar = this.f40756d;
        gVar.getClass();
        return gVar.b(j11 - this.f40758f, this.f40757e) + jE;
    }

    public final long e(long j11) {
        g gVar = this.f40756d;
        gVar.getClass();
        return gVar.a(j11 - this.f40758f);
    }

    public final boolean f(long j11, long j12) {
        g gVar = this.f40756d;
        gVar.getClass();
        return gVar.C() || j12 == -9223372036854775807L || d(j11) <= j12;
    }
}
