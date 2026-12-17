package f00;

import java.io.Serializable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class n1 implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f18851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Serializable f18852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Serializable f18853e;

    public n1(Executor executor, int i11) {
        this.f18850b = 1;
        this.f18853e = new LinkedBlockingQueue();
        if (!(i11 > 0)) {
            throw new IllegalArgumentException("concurrency must be positive.");
        }
        this.f18851c = executor;
        this.f18852d = new Semaphore(i11, true);
    }

    public void b() {
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f18852d;
        AtomicReference atomicReference = (AtomicReference) this.f18853e;
        do {
            Thread threadCurrentThread = Thread.currentThread();
            while (!atomicReference.compareAndSet(null, threadCurrentThread)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            while (true) {
                try {
                    Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                    if (runnable == null) {
                        break;
                    }
                    try {
                        runnable.run();
                    } catch (Throwable th2) {
                        ((Thread.UncaughtExceptionHandler) this.f18851c).uncaughtException(Thread.currentThread(), th2);
                    }
                } catch (Throwable th3) {
                    atomicReference.set(null);
                    throw th3;
                }
            }
            atomicReference.set(null);
        } while (!concurrentLinkedQueue.isEmpty());
    }

    public void c(Runnable runnable) {
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f18852d;
        tc.b.k(runnable, "runnable is null");
        concurrentLinkedQueue.add(runnable);
    }

    public void d() {
        Semaphore semaphore = (Semaphore) this.f18852d;
        while (semaphore.tryAcquire()) {
            Runnable runnable = (Runnable) ((LinkedBlockingQueue) this.f18853e).poll();
            if (runnable == null) {
                semaphore.release();
                return;
            }
            ((Executor) this.f18851c).execute(new t2.q(5, this, runnable));
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f18850b) {
            case 0:
                c(runnable);
                b();
                break;
            default:
                ((LinkedBlockingQueue) this.f18853e).offer(runnable);
                d();
                break;
        }
    }

    public gf.h f(Runnable runnable, long j11, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        m1 m1Var = new m1(runnable);
        return new gf.h(m1Var, scheduledExecutorService.schedule(new cb.c(this, m1Var, runnable, 5), j11, timeUnit));
    }

    public void g() {
        tc.b.p("Not called from the SynchronizationContext", Thread.currentThread() == ((AtomicReference) this.f18853e).get());
    }

    public n1(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f18850b = 0;
        this.f18852d = new ConcurrentLinkedQueue();
        this.f18853e = new AtomicReference();
        this.f18851c = uncaughtExceptionHandler;
    }
}
