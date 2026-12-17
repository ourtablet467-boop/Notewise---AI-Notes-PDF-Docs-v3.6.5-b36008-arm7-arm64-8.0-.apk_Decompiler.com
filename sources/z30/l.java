package z30;

import com.google.android.gms.common.api.internal.u0;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends AtomicReference implements Callable, r30.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final FutureTask f47387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final FutureTask f47388f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Runnable f47389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f47390c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Thread f47391d;

    static {
        u0 u0Var = v30.a.f42141a;
        f47387e = new FutureTask(u0Var, null);
        f47388f = new FutureTask(u0Var, null);
    }

    public l(Runnable runnable) {
        this.f47389b = runnable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        FutureTask futureTask = f47387e;
        this.f47391d = Thread.currentThread();
        try {
            try {
                this.f47389b.run();
                return null;
            } finally {
                lazySet(futureTask);
                this.f47391d = null;
            }
        } catch (Throwable th2) {
            la.q.a(th2);
            throw th2;
        }
    }

    @Override // r30.b
    public final void dispose() {
        FutureTask futureTask;
        Future future = (Future) get();
        if (future == f47387e || future == (futureTask = f47388f) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        if (this.f47391d == Thread.currentThread()) {
            future.cancel(false);
        } else {
            future.cancel(this.f47390c);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Future future = (Future) get();
        if (future == f47387e) {
            str = "Finished";
        } else if (future == f47388f) {
            str = "Disposed";
        } else if (this.f47391d != null) {
            str = "Running on " + this.f47391d;
        } else {
            str = "Waiting";
        }
        return l.class.getSimpleName() + "[" + str + "]";
    }
}
