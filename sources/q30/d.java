package q30;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    static {
        Boolean.getBoolean("rx3.scheduler.use-nanotime");
        long jLongValue = Long.getLong("rx3.scheduler.drift-tolerance", 15L).longValue();
        String property = System.getProperty("rx3.scheduler.drift-tolerance-unit", "minutes");
        if ("seconds".equalsIgnoreCase(property)) {
            TimeUnit.SECONDS.toNanos(jLongValue);
        } else if ("milliseconds".equalsIgnoreCase(property)) {
            TimeUnit.MILLISECONDS.toNanos(jLongValue);
        } else {
            TimeUnit.MINUTES.toNanos(jLongValue);
        }
    }

    public abstract c a();

    public r30.b b(Runnable runnable, long j11, TimeUnit timeUnit) {
        c cVarA = a();
        Objects.requireNonNull(runnable, "run is null");
        b bVar = new b(runnable, cVarA);
        cVarA.a(bVar, j11, timeUnit);
        return bVar;
    }
}
