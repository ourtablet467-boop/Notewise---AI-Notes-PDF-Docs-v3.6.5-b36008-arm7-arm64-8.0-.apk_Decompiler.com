package e4;

import j3.n;
import j3.z;
import java.io.EOFException;
import java.io.IOException;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f17708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f17711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f17714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f17715i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f17716j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f17717l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f17718m;

    public b(i iVar, long j11, long j12, long j13, long j14, boolean z5) {
        tc.b.e(j11 >= 0 && j12 > j11);
        this.f17711e = iVar;
        this.f17709c = j11;
        this.f17710d = j12;
        if (j13 == j12 - j11 || z5) {
            this.f17713g = j14;
            this.f17712f = 4;
        } else {
            this.f17712f = 0;
        }
        this.f17708b = new f();
    }

    @Override // e4.g
    public final void A(long j11) {
        this.f17715i = d0.i(j11, 0L, this.f17713g - 1);
        this.f17712f = 2;
        this.f17716j = this.f17709c;
        this.k = this.f17710d;
        this.f17717l = 0L;
        this.f17718m = this.f17713g;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c9  */
    @Override // e4.g
    public final long g(n nVar) throws IOException {
        long j11;
        long j12;
        long jI;
        int i11 = this.f17712f;
        long j13 = this.f17710d;
        f fVar = this.f17708b;
        if (i11 == 0) {
            j11 = 0;
            long position = nVar.getPosition();
            this.f17714h = position;
            this.f17712f = 1;
            long j14 = j13 - 65307;
            if (j14 > position) {
                return j14;
            }
        } else if (i11 != 1) {
            if (i11 == 2) {
                if (this.f17716j == this.k) {
                    jI = -1;
                } else {
                    long position2 = nVar.getPosition();
                    if (fVar.b(nVar, this.k)) {
                        fVar.a(nVar, false);
                        nVar.s();
                        long j15 = this.f17715i;
                        long j16 = fVar.f17730b;
                        long j17 = j15 - j16;
                        j12 = 2;
                        int i12 = fVar.f17732d + fVar.f17733e;
                        if (0 > j17 || j17 >= 72000) {
                            if (j17 < 0) {
                                this.k = position2;
                                this.f17718m = j16;
                            } else {
                                this.f17716j = nVar.getPosition() + ((long) i12);
                                this.f17717l = fVar.f17730b;
                            }
                            long j18 = this.k;
                            long j19 = this.f17716j;
                            if (j18 - j19 < 100000) {
                                this.k = j19;
                                jI = j19;
                            } else {
                                long position3 = nVar.getPosition() - (((long) i12) * (j17 <= 0 ? 2L : 1L));
                                long j21 = this.k;
                                long j22 = this.f17716j;
                                jI = d0.i((((j21 - j22) * j17) / (this.f17718m - this.f17717l)) + position3, j22, j21 - 1);
                            }
                        } else {
                            jI = -1;
                        }
                    } else {
                        jI = this.f17716j;
                        if (jI == position2) {
                            throw new IOException("No ogg page can be found.");
                        }
                    }
                    if (jI != -1) {
                        return jI;
                    }
                    this.f17712f = 3;
                }
                j12 = 2;
                if (jI != -1) {
                    return jI;
                }
                this.f17712f = 3;
            } else {
                if (i11 != 3) {
                    if (i11 == 4) {
                        return -1L;
                    }
                    throw new IllegalStateException();
                }
                j12 = 2;
            }
            while (true) {
                fVar.b(nVar, -1L);
                fVar.a(nVar, false);
                if (fVar.f17730b > this.f17715i) {
                    nVar.s();
                    this.f17712f = 4;
                    return -(this.f17717l + j12);
                }
                nVar.t(fVar.f17732d + fVar.f17733e);
                this.f17716j = nVar.getPosition();
                this.f17717l = fVar.f17730b;
            }
        } else {
            j11 = 0;
        }
        fVar.f17729a = 0;
        fVar.f17730b = j11;
        fVar.f17731c = 0;
        fVar.f17732d = 0;
        fVar.f17733e = 0;
        if (!fVar.b(nVar, -1L)) {
            throw new EOFException();
        }
        fVar.a(nVar, false);
        nVar.t(fVar.f17732d + fVar.f17733e);
        long j23 = fVar.f17730b;
        while ((fVar.f17729a & 4) != 4 && fVar.b(nVar, -1L) && nVar.getPosition() < j13 && fVar.a(nVar, true)) {
            try {
                nVar.t(fVar.f17732d + fVar.f17733e);
                j23 = fVar.f17730b;
            } catch (EOFException unused) {
            }
        }
        this.f17713g = j23;
        this.f17712f = 4;
        return this.f17714h;
    }

    @Override // e4.g
    public final z o() {
        if (this.f17713g != 0) {
            return new a(this);
        }
        return null;
    }
}
