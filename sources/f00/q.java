package f00;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class q implements Comparable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f18866e = new i(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f18867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f18868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f18869h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f18870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f18872d;

    static {
        long nanos = TimeUnit.DAYS.toNanos(36500L);
        f18867f = nanos;
        f18868g = -nanos;
        f18869h = TimeUnit.SECONDS.toNanos(1L);
    }

    public q(long j11) {
        i iVar = f18866e;
        long jNanoTime = System.nanoTime();
        this.f18870b = iVar;
        long jMin = Math.min(f18867f, Math.max(f18868g, j11));
        this.f18871c = jNanoTime + jMin;
        this.f18872d = jMin <= 0;
    }

    public final boolean a() {
        if (!this.f18872d) {
            long j11 = this.f18871c;
            this.f18870b.getClass();
            if (j11 - System.nanoTime() > 0) {
                return false;
            }
            this.f18872d = true;
        }
        return true;
    }

    public final long b() {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        this.f18870b.getClass();
        long jNanoTime = System.nanoTime();
        if (!this.f18872d && this.f18871c - jNanoTime <= 0) {
            this.f18872d = true;
        }
        return timeUnit.convert(this.f18871c - jNanoTime, timeUnit);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        q qVar = (q) obj;
        i iVar = qVar.f18870b;
        i iVar2 = this.f18870b;
        if (iVar2 == iVar) {
            long j11 = this.f18871c - qVar.f18871c;
            if (j11 < 0) {
                return -1;
            }
            return j11 > 0 ? 1 : 0;
        }
        throw new AssertionError("Tickers (" + iVar2 + " and " + qVar.f18870b + ") don't match. Custom Ticker should only be used in tests!");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        i iVar = qVar.f18870b;
        i iVar2 = this.f18870b;
        if (iVar2 != null ? iVar2 == iVar : iVar == null) {
            return this.f18871c == qVar.f18871c;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.asList(this.f18870b, Long.valueOf(this.f18871c)).hashCode();
    }

    public final String toString() {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long jB = b();
        long jAbs = Math.abs(jB);
        long j11 = f18869h;
        long j12 = jAbs / j11;
        long jAbs2 = Math.abs(jB) % j11;
        StringBuilder sb2 = new StringBuilder();
        if (jB < 0) {
            sb2.append('-');
        }
        sb2.append(j12);
        if (jAbs2 > 0) {
            sb2.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        }
        sb2.append("s from now");
        i iVar = f18866e;
        i iVar2 = this.f18870b;
        if (iVar2 != iVar) {
            sb2.append(" (ticker=" + iVar2 + ")");
        }
        return sb2.toString();
    }
}
