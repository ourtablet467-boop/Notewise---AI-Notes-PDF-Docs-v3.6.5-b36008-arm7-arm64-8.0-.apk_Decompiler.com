package v2;

import java.math.RoundingMode;
import java.util.List;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class n extends s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f42114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f42115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f42116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f42117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f42118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f42119i;

    public n(j jVar, long j11, long j12, long j13, long j14, List list, long j15, long j16, long j17) {
        super(jVar, j11, j12);
        this.f42114d = j13;
        this.f42115e = j14;
        this.f42116f = list;
        this.f42119i = j15;
        this.f42117g = j16;
        this.f42118h = j17;
    }

    public final long b(long j11, long j12) {
        long jD = d(j11);
        return jD != -1 ? jD : (int) (f((j12 - this.f42118h) + this.f42119i, j11) - c(j11, j12));
    }

    public final long c(long j11, long j12) {
        long jD = d(j11);
        long j13 = this.f42114d;
        if (jD == -1) {
            long j14 = this.f42117g;
            if (j14 != -9223372036854775807L) {
                return Math.max(j13, f((j12 - this.f42118h) - j14, j11));
            }
        }
        return j13;
    }

    public abstract long d(long j11);

    public final long e(long j11, long j12) {
        long j13 = this.f42128b;
        long j14 = this.f42114d;
        List list = this.f42116f;
        if (list != null) {
            return (((q) list.get((int) (j11 - j14))).f42124b * 1000000) / j13;
        }
        long jD = d(j12);
        return (jD == -1 || j11 != (j14 + jD) - 1) ? (this.f42115e * 1000000) / j13 : j12 - g(j11);
    }

    public final long f(long j11, long j12) {
        long jD = d(j12);
        long j13 = this.f42114d;
        if (jD != 0) {
            if (this.f42116f != null) {
                long j14 = (jD + j13) - 1;
                long j15 = j13;
                while (j15 <= j14) {
                    long j16 = ((j14 - j15) / 2) + j15;
                    long jG = g(j16);
                    if (jG < j11) {
                        j15 = j16 + 1;
                    } else {
                        if (jG <= j11) {
                            return j16;
                        }
                        j14 = j16 - 1;
                    }
                }
                return j15 == j13 ? j15 : j14;
            }
            long j17 = (j11 / ((this.f42115e * 1000000) / this.f42128b)) + j13;
            if (j17 >= j13) {
                return jD == -1 ? j17 : Math.min(j17, (j13 + jD) - 1);
            }
        }
        return j13;
    }

    public final long g(long j11) {
        long j12 = this.f42114d;
        List list = this.f42116f;
        long j13 = list != null ? ((q) list.get((int) (j11 - j12))).f42123a - this.f42129c : (j11 - j12) * this.f42115e;
        String str = d0.f29648a;
        return d0.R(j13, 1000000L, this.f42128b, RoundingMode.DOWN);
    }

    public abstract j h(k kVar, long j11);

    public boolean i() {
        return this.f42116f != null;
    }
}
