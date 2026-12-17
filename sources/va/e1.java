package va;

import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e1 extends n1 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AtomicLong f42529m = new AtomicLong(Long.MIN_VALUE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d1 f42530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d1 f42531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PriorityBlockingQueue f42532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedBlockingQueue f42533h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b1 f42534i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b1 f42535j;
    public final Object k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Semaphore f42536l;

    public e1(h1 h1Var) {
        super(h1Var);
        this.k = new Object();
        this.f42536l = new Semaphore(2);
        this.f42532g = new PriorityBlockingQueue();
        this.f42533h = new LinkedBlockingQueue();
        this.f42534i = new b1(this, "Thread death: Uncaught exception on worker thread");
        this.f42535j = new b1(this, "Thread death: Uncaught exception on network thread");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // h00.h1
    public final void F() {
        if (Thread.currentThread() != this.f42530e) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // va.n1
    public final boolean G() {
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void J() {
        if (Thread.currentThread() != this.f42531f) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void K() {
        if (Thread.currentThread() == this.f42530e) {
            throw new IllegalStateException("Call not expected from worker thread");
        }
    }

    public final boolean L() {
        return Thread.currentThread() == this.f42530e;
    }

    public final c1 M(Callable callable) {
        H();
        c1 c1Var = new c1(this, callable, false);
        if (Thread.currentThread() != this.f42530e) {
            S(c1Var);
            return c1Var;
        }
        if (!this.f42532g.isEmpty()) {
            o0 o0Var = ((h1) this.f21090c).f42618g;
            h1.m(o0Var);
            o0Var.k.a("Callable skipped the worker queue.");
        }
        c1Var.run();
        return c1Var;
    }

    public final c1 N(Callable callable) {
        H();
        c1 c1Var = new c1(this, callable, true);
        if (Thread.currentThread() == this.f42530e) {
            c1Var.run();
            return c1Var;
        }
        S(c1Var);
        return c1Var;
    }

    public final void O(Runnable runnable) {
        H();
        p9.e0.g(runnable);
        S(new c1(this, runnable, false, "Task exception on worker thread"));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Object P(AtomicReference atomicReference, long j11, String str, Runnable runnable) {
        synchronized (atomicReference) {
            e1 e1Var = ((h1) this.f21090c).f42619h;
            h1.m(e1Var);
            e1Var.O(runnable);
            try {
                atomicReference.wait(j11);
            } catch (InterruptedException unused) {
                o0 o0Var = ((h1) this.f21090c).f42618g;
                h1.m(o0Var);
                m0 m0Var = o0Var.k;
                StringBuilder sb2 = new StringBuilder(str.length() + 24);
                sb2.append("Interrupted waiting for ");
                sb2.append(str);
                m0Var.a(sb2.toString());
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            o0 o0Var2 = ((h1) this.f21090c).f42618g;
            h1.m(o0Var2);
            o0Var2.k.a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final void Q(Runnable runnable) {
        H();
        S(new c1(this, runnable, true, "Task exception on worker thread"));
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void R(Runnable runnable) {
        H();
        c1 c1Var = new c1(this, runnable, false, "Task exception on network thread");
        synchronized (this.k) {
            try {
                LinkedBlockingQueue linkedBlockingQueue = this.f42533h;
                linkedBlockingQueue.add(c1Var);
                d1 d1Var = this.f42531f;
                if (d1Var == null) {
                    d1 d1Var2 = new d1(this, "Measurement Network", linkedBlockingQueue);
                    this.f42531f = d1Var2;
                    d1Var2.setUncaughtExceptionHandler(this.f42535j);
                    this.f42531f.start();
                } else {
                    Object obj = d1Var.f42483b;
                    synchronized (obj) {
                        try {
                            obj.notifyAll();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void S(c1 c1Var) {
        synchronized (this.k) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.f42532g;
                priorityBlockingQueue.add(c1Var);
                d1 d1Var = this.f42530e;
                if (d1Var == null) {
                    d1 d1Var2 = new d1(this, "Measurement Worker", priorityBlockingQueue);
                    this.f42530e = d1Var2;
                    d1Var2.setUncaughtExceptionHandler(this.f42534i);
                    this.f42530e.start();
                } else {
                    Object obj = d1Var.f42483b;
                    synchronized (obj) {
                        try {
                            obj.notifyAll();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
