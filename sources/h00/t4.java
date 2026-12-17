package h00;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class t4 implements Executor, Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f21431e = Logger.getLogger(t4.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final w4 f21432f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f21433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentLinkedQueue f21434c = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int f21435d = 0;

    static {
        w4 s4Var;
        try {
            s4Var = new r4(AtomicIntegerFieldUpdater.newUpdater(t4.class, "d"));
        } catch (Throwable th2) {
            f21431e.log(Level.SEVERE, "FieldUpdaterAtomicHelper failed", th2);
            s4Var = new s4();
        }
        f21432f = s4Var;
    }

    public t4(Executor executor) {
        tc.b.k(executor, "'executor' must not be null.");
        this.f21433b = executor;
    }

    public final void b(Runnable runnable) {
        w4 w4Var = f21432f;
        if (w4Var.r(this)) {
            try {
                this.f21433b.execute(this);
            } catch (Throwable th2) {
                if (runnable != null) {
                    this.f21434c.remove(runnable);
                }
                w4Var.s(this);
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        tc.b.k(runnable, "'r' must not be null.");
        this.f21434c.add(runnable);
        b(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        w4 w4Var = f21432f;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f21434c;
        while (true) {
            try {
                Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                if (runnable == null) {
                    break;
                }
                try {
                    runnable.run();
                } catch (RuntimeException e10) {
                    f21431e.log(Level.SEVERE, "Exception while executing runnable " + runnable, (Throwable) e10);
                }
            } catch (Throwable th2) {
                w4Var.s(this);
                throw th2;
            }
        }
        w4Var.s(this);
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        b(null);
    }
}
