package c4;

import j3.a0;
import j3.y;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long[] f4073g;

    public j(long j11, int i11, long j12, int i12, long j13, long[] jArr) {
        this.f4067a = j11;
        this.f4068b = i11;
        this.f4069c = j12;
        this.f4070d = i12;
        this.f4071e = j13;
        this.f4073g = jArr;
        long j14 = -1;
        if (j13 != -1) {
            j14 = j11 + j13;
        }
        this.f4072f = j14;
    }

    @Override // c4.h
    public final long a(long j11) {
        long j12 = j11 - this.f4067a;
        if (!c() || j12 <= this.f4068b) {
            return 0L;
        }
        long[] jArr = this.f4073g;
        jArr.getClass();
        double d11 = (j12 * 256.0d) / this.f4071e;
        int iE = d0.e(jArr, (long) d11, true);
        long j13 = this.f4069c;
        long j14 = (((long) iE) * j13) / 100;
        long j15 = jArr[iE];
        int i11 = iE + 1;
        long j16 = (j13 * ((long) i11)) / 100;
        long j17 = iE == 99 ? 256L : jArr[i11];
        return Math.round((j15 == j17 ? 0.0d : (d11 - j15) / (j17 - j15)) * (j16 - j14)) + j14;
    }

    @Override // c4.h
    public final long b() {
        return this.f4072f;
    }

    @Override // j3.z
    public final boolean c() {
        return this.f4073g != null;
    }

    @Override // j3.z
    public final y e(long j11) {
        double d11;
        double d12;
        boolean zC = c();
        int i11 = this.f4068b;
        long j12 = this.f4067a;
        if (!zC) {
            a0 a0Var = new a0(0L, j12 + ((long) i11));
            return new y(a0Var, a0Var);
        }
        long jI = d0.i(j11, 0L, this.f4069c);
        double d13 = (jI * 100.0d) / this.f4069c;
        double d14 = 0.0d;
        if (d13 <= 0.0d) {
            d11 = 256.0d;
        } else if (d13 >= 100.0d) {
            d11 = 256.0d;
            d14 = 256.0d;
        } else {
            int i12 = (int) d13;
            long[] jArr = this.f4073g;
            jArr.getClass();
            double d15 = jArr[i12];
            if (i12 == 99) {
                d11 = 256.0d;
                d12 = 256.0d;
            } else {
                d11 = 256.0d;
                d12 = jArr[i12 + 1];
            }
            d14 = ((d12 - d15) * (d13 - ((double) i12))) + d15;
        }
        long j13 = this.f4071e;
        a0 a0Var2 = new a0(jI, j12 + d0.i(Math.round((d14 / d11) * j13), i11, j13 - 1));
        return new y(a0Var2, a0Var2);
    }

    @Override // c4.h
    public final int f() {
        return this.f4070d;
    }

    @Override // j3.z
    public final long g() {
        return this.f4069c;
    }
}
