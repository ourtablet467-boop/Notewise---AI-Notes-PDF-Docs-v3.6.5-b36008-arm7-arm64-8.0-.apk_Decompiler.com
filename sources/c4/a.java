package c4;

import j3.a0;
import j3.y;
import j3.z;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements h, z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f4030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4031j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f4032l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f4033m;

    public a(long j11, long j12, int i11, int i12, boolean z5, boolean z11) {
        this.f4022a = j11;
        this.f4023b = j12;
        this.f4024c = i12 == -1 ? 1 : i12;
        this.f4026e = i11;
        this.f4028g = z5;
        this.f4029h = z11;
        if (j11 == -1) {
            this.f4025d = -1L;
            this.f4027f = -9223372036854775807L;
        } else {
            long j13 = j11 - j12;
            this.f4025d = j13;
            this.f4027f = (Math.max(0L, j13) * 8000000) / ((long) i11);
        }
        this.f4030i = j12;
        this.f4031j = i11;
        this.k = i12;
        this.f4032l = z5;
        if (j11 == -1) {
            j11 = -1;
        }
        this.f4033m = j11;
    }

    @Override // c4.h
    public final long a(long j11) {
        return (Math.max(0L, j11 - this.f4023b) * 8000000) / ((long) this.f4026e);
    }

    @Override // c4.h
    public final long b() {
        return this.f4033m;
    }

    @Override // j3.z
    public final boolean c() {
        return this.f4025d != -1 || this.f4028g;
    }

    @Override // j3.z
    public final boolean d() {
        return this.f4029h;
    }

    @Override // j3.z
    public final y e(long j11) {
        long j12 = this.f4025d;
        long j13 = this.f4023b;
        if (j12 == -1 && !this.f4028g) {
            a0 a0Var = new a0(0L, j13);
            return new y(a0Var, a0Var);
        }
        int i11 = this.f4026e;
        long j14 = this.f4024c;
        long jMin = (((((long) i11) * j11) / 8000000) / j14) * j14;
        if (j12 != -1) {
            jMin = Math.min(jMin, j12 - j14);
        }
        long jMax = Math.max(jMin, 0L) + j13;
        long jMax2 = (Math.max(0L, jMax - j13) * 8000000) / ((long) i11);
        a0 a0Var2 = new a0(jMax2, jMax);
        if (j12 != -1 && jMax2 < j11) {
            long j15 = jMax + j14;
            if (j15 < this.f4022a) {
                return new y(a0Var2, new a0((Math.max(0L, j15 - j13) * 8000000) / ((long) i11), j15));
            }
        }
        return new y(a0Var2, a0Var2);
    }

    @Override // c4.h
    public final int f() {
        return this.f4031j;
    }

    @Override // j3.z
    public final long g() {
        return this.f4027f;
    }
}
