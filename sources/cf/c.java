package cf;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends ScheduledThreadPoolExecutor implements AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f4203b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, d dVar) {
        super(1, dVar);
        this.f4203b = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[PHI: r7
      0x002f: PHI (r7v1 java.lang.Throwable) = 
      (r7v0 java.lang.Throwable)
      (r7v0 java.lang.Throwable)
      (r7v3 java.lang.Throwable)
      (r7v0 java.lang.Throwable)
      (r7v0 java.lang.Throwable)
     binds: [B:3:0x0005, B:5:0x000b, B:14:0x002a, B:20:0x002f, B:8:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th2) {
        super.afterExecute(runnable, th2);
        if (th2 == null && (runnable instanceof Future)) {
            Future future = (Future) runnable;
            try {
                if (future.isDone()) {
                    future.get();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (CancellationException unused2) {
            } catch (ExecutionException e10) {
                th2 = e10.getCause();
            }
        }
        if (th2 != null) {
            this.f4203b.f4209d.c(th2);
        }
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        if (this == ForkJoinPool.commonPool()) {
            return;
        }
        boolean zIsTerminated = isTerminated();
        if (!zIsTerminated) {
            shutdown();
            boolean z5 = false;
            loop0: while (true) {
                while (true) {
                    if (zIsTerminated) {
                        break loop0;
                    }
                    try {
                        zIsTerminated = awaitTermination(1L, TimeUnit.DAYS);
                    } catch (InterruptedException unused) {
                        if (!z5) {
                            shutdownNow();
                            z5 = true;
                        }
                    }
                }
            }
            if (z5) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
