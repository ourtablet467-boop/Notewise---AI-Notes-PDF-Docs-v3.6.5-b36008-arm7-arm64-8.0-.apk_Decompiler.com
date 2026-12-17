package tc;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f40190a = h0.f40213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f40191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f40192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f40193d;

    public final long a(TimeUnit timeUnit) {
        long jNanoTime;
        if (this.f40191b) {
            this.f40190a.getClass();
            jNanoTime = (System.nanoTime() - this.f40193d) + this.f40192c;
        } else {
            jNanoTime = this.f40192c;
        }
        return timeUnit.convert(jNanoTime, TimeUnit.NANOSECONDS);
    }

    public final void b() {
        b.p("This stopwatch is already running.", !this.f40191b);
        this.f40191b = true;
        this.f40190a.getClass();
        this.f40193d = System.nanoTime();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String toString() {
        long jNanoTime;
        String str;
        if (this.f40191b) {
            this.f40190a.getClass();
            jNanoTime = (System.nanoTime() - this.f40193d) + this.f40192c;
        } else {
            jNanoTime = this.f40192c;
        }
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
            timeUnit = TimeUnit.HOURS;
            if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                timeUnit = TimeUnit.MINUTES;
                if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                    timeUnit = TimeUnit.SECONDS;
                    if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                        timeUnit = TimeUnit.MILLISECONDS;
                        if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                            timeUnit = TimeUnit.MICROSECONDS;
                            if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                                timeUnit = timeUnit2;
                            }
                        }
                    }
                }
            }
        }
        double dConvert = jNanoTime / timeUnit2.convert(1L, timeUnit);
        StringBuilder sb2 = new StringBuilder();
        int i11 = o.f40216a;
        sb2.append(String.format(Locale.ROOT, "%.4g", Double.valueOf(dConvert)));
        sb2.append(" ");
        switch (z.f40230a[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "μs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = "s";
                break;
            case 5:
                str = "min";
                break;
            case 6:
                str = "h";
                break;
            case 7:
                str = "d";
                break;
            default:
                throw new AssertionError();
        }
        sb2.append(str);
        return sb2.toString();
    }
}
