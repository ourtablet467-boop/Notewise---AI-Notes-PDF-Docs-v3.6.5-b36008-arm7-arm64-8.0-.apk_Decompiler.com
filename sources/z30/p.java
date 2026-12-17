package z30;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class p extends q30.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f47402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ScheduledExecutorService f47403c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f47404a;

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f47403c = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f47402b = new k("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.single-priority", 5).intValue())), true);
    }

    public p() {
        AtomicReference atomicReference = new AtomicReference();
        this.f47404a = atomicReference;
        boolean z5 = n.f47398a;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, f47402b);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(n.f47398a);
        atomicReference.lazySet(scheduledThreadPoolExecutor);
    }

    @Override // q30.d
    public final q30.c a() {
        return new o((ScheduledExecutorService) this.f47404a.get());
    }

    @Override // q30.d
    public final r30.b b(Runnable runnable, long j11, TimeUnit timeUnit) {
        Future future;
        Objects.requireNonNull(runnable, "run is null");
        l lVar = new l(runnable);
        AtomicReference atomicReference = this.f47404a;
        try {
            Future futureSubmit = j11 <= 0 ? ((ScheduledExecutorService) atomicReference.get()).submit(lVar) : ((ScheduledExecutorService) atomicReference.get()).schedule(lVar, j11, timeUnit);
            do {
                future = (Future) lVar.get();
                if (future == l.f47387e) {
                    break;
                }
                if (future == l.f47388f) {
                    if (lVar.f47391d == Thread.currentThread()) {
                        futureSubmit.cancel(false);
                        return lVar;
                    }
                    futureSubmit.cancel(lVar.f47390c);
                    return lVar;
                }
            } while (!lVar.compareAndSet(future, futureSubmit));
            return lVar;
        } catch (RejectedExecutionException e10) {
            la.q.a(e10);
            return u30.c.f40822b;
        }
    }
}
