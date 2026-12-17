package w20;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f43794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f43795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicLong f43796c;

    public g(double d11, double d12) {
        double d13 = d11 / 1.0E9d;
        this.f43794a = d13;
        long j11 = (long) (d12 / d13);
        this.f43795b = j11;
        this.f43796c = new AtomicLong(System.nanoTime() - j11);
    }

    public final boolean a(double d11) {
        AtomicLong atomicLong;
        long j11;
        long jNanoTime;
        long j12;
        long j13 = (long) (d11 / this.f43794a);
        do {
            atomicLong = this.f43796c;
            j11 = atomicLong.get();
            jNanoTime = System.nanoTime();
            long j14 = jNanoTime - j11;
            long j15 = this.f43795b;
            if (j14 > j15) {
                j14 = j15;
            }
            j12 = j14 - j13;
            if (j12 < 0) {
                return false;
            }
        } while (!atomicLong.compareAndSet(j11, jNanoTime - j12));
        return true;
    }
}
