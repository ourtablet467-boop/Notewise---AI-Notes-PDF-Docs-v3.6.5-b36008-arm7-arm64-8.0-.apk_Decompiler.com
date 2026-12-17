package n2;

import java.math.RoundingMode;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f29636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f29637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f29638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThreadLocal f29639d = new ThreadLocal();

    public b0(long j11) {
        e(j11);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final synchronized long a(long j11) {
        long j12;
        if (j11 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            synchronized (this) {
                try {
                    if (!(this.f29637b != -9223372036854775807L)) {
                        long jLongValue = this.f29636a;
                        if (jLongValue == 9223372036854775806L) {
                            Long l11 = (Long) this.f29639d.get();
                            l11.getClass();
                            jLongValue = l11.longValue();
                        }
                        this.f29637b = jLongValue - j11;
                        notifyAll();
                    }
                    this.f29638c = j11;
                    j12 = j11 + this.f29637b;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return j12;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized long b(long j11) {
        if (j11 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j12 = this.f29638c;
            if (j12 != -9223372036854775807L) {
                String str = d0.f29648a;
                long jR = d0.R(j12, 90000L, 1000000L, RoundingMode.DOWN);
                long j13 = (4294967296L + jR) / 8589934592L;
                long j14 = ((j13 - 1) * 8589934592L) + j11;
                long j15 = (j13 * 8589934592L) + j11;
                if (Math.abs(j14 - jR) < Math.abs(j15 - jR)) {
                    j11 = j14;
                } else {
                    j11 = j15;
                }
            }
            long j16 = j11;
            String str2 = d0.f29648a;
            return a(d0.R(j16, 1000000L, 90000L, RoundingMode.DOWN));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized long c(long j11) {
        if (j11 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j12 = this.f29638c;
            if (j12 != -9223372036854775807L) {
                String str = d0.f29648a;
                long jR = d0.R(j12, 90000L, 1000000L, RoundingMode.DOWN);
                long j13 = jR / 8589934592L;
                long j14 = (j13 * 8589934592L) + j11;
                long j15 = ((j13 + 1) * 8589934592L) + j11;
                if (j14 >= jR) {
                    j11 = j14;
                } else {
                    j11 = j15;
                }
            }
            long j16 = j11;
            String str2 = d0.f29648a;
            return a(d0.R(j16, 1000000L, 90000L, RoundingMode.DOWN));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized long d() {
        long j11;
        try {
            j11 = this.f29636a;
            if (j11 == LongCompanionObject.MAX_VALUE || j11 == 9223372036854775806L) {
                j11 = -9223372036854775807L;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return j11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized void e(long j11) {
        try {
            this.f29636a = j11;
            this.f29637b = j11 == LongCompanionObject.MAX_VALUE ? 0L : -9223372036854775807L;
            this.f29638c = -9223372036854775807L;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
