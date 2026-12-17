package y;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import oa.mc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g implements ListenableFuture {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f45764e = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f45765f = Logger.getLogger(g.class.getName());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final mc f45766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f45767h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f45768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile c f45769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile f f45770d;

    static {
        mc eVar;
        try {
            eVar = new d(AtomicReferenceFieldUpdater.newUpdater(f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(f.class, f.class, com.huawei.hms.feature.dynamic.e.b.f10563a), AtomicReferenceFieldUpdater.newUpdater(g.class, f.class, "d"), AtomicReferenceFieldUpdater.newUpdater(g.class, c.class, "c"), AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, com.huawei.hms.feature.dynamic.e.b.f10563a));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            eVar = new e();
        }
        f45766g = eVar;
        if (th != null) {
            f45765f.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f45767h = new Object();
    }

    public static void c(g gVar) {
        f fVar;
        c cVar;
        c cVar2;
        c cVar3;
        do {
            fVar = gVar.f45770d;
        } while (!f45766g.c(gVar, fVar, f.f45761c));
        while (true) {
            cVar = null;
            if (fVar == null) {
                break;
            }
            Thread thread = fVar.f45762a;
            if (thread != null) {
                fVar.f45762a = null;
                LockSupport.unpark(thread);
            }
            fVar = fVar.f45763b;
        }
        gVar.b();
        do {
            cVar2 = gVar.f45769c;
        } while (!f45766g.a(gVar, cVar2, c.f45752d));
        while (true) {
            cVar3 = cVar;
            cVar = cVar2;
            if (cVar == null) {
                break;
            }
            cVar2 = cVar.f45755c;
            cVar.f45755c = cVar3;
        }
        while (cVar3 != null) {
            c cVar4 = cVar3.f45755c;
            e(cVar3.f45753a, cVar3.f45754b);
            cVar3 = cVar4;
        }
    }

    public static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f45765f.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static Object f(Object obj) throws ExecutionException {
        Object obj2 = obj;
        if (obj2 instanceof a) {
            Throwable th2 = ((a) obj2).f45750b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th2);
            throw cancellationException;
        }
        if (obj2 instanceof b) {
            throw new ExecutionException(((b) obj2).f45751a);
        }
        if (obj2 == f45767h) {
            obj2 = null;
        }
        return obj2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Object g(Future future) {
        Object obj;
        Future future2 = future;
        boolean z5 = false;
        while (true) {
            try {
                obj = future2.get();
                break;
            } catch (InterruptedException unused) {
                z5 = true;
            } catch (Throwable th2) {
                if (z5) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb2) {
        try {
            Object objG = g(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(objG == this ? "this future" : String.valueOf(objG));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append("]");
        }
    }

    public void b() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        a aVar;
        Object obj = this.f45768b;
        if (obj == null) {
            if (f45764e) {
                aVar = new a(new CancellationException("Future.cancel() was called."), z5);
            } else {
                aVar = z5 ? a.f45747c : a.f45748d;
            }
            if (f45766g.b(this, obj, aVar)) {
                c(this);
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void d(Runnable runnable, Executor executor) {
        executor.getClass();
        c cVar = this.f45769c;
        c cVar2 = c.f45752d;
        if (cVar != cVar2) {
            c cVar3 = new c(runnable, executor);
            do {
                cVar3.f45755c = cVar;
                if (f45766g.a(this, cVar, cVar3)) {
                    return;
                } else {
                    cVar = this.f45769c;
                }
            } while (cVar != cVar2);
        }
        e(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j11, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        f fVar = f.f45761c;
        long nanos = timeUnit.toNanos(j11);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f45768b;
        if (obj != null) {
            return f(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            f fVar2 = this.f45770d;
            if (fVar2 != fVar) {
                f fVar3 = new f();
                while (true) {
                    mc mcVar = f45766g;
                    mcVar.d(fVar3, fVar2);
                    if (mcVar.c(this, fVar2, fVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                i(fVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f45768b;
                            if (obj2 != null) {
                                return f(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        i(fVar3);
                        break;
                    }
                    fVar2 = this.f45770d;
                    if (fVar2 == fVar) {
                    }
                }
            }
            return f(this.f45768b);
        }
        while (nanos > 0) {
            Object obj3 = this.f45768b;
            if (obj3 != null) {
                return f(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbG = xt.c.g(j11, "Waited ", " ");
        sbG.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbG.toString();
        if (nanos + 1000 < 0) {
            String strC = xt.c.c(string3, " (plus ");
            long j12 = -nanos;
            long jConvert = timeUnit.convert(j12, TimeUnit.NANOSECONDS);
            long nanos2 = j12 - timeUnit.toNanos(jConvert);
            boolean z5 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strC2 = strC + jConvert + " " + lowerCase;
                if (z5) {
                    strC2 = xt.c.c(strC2, ",");
                }
                strC = xt.c.c(strC2, " ");
            }
            if (z5) {
                strC = strC + nanos2 + " nanoseconds ";
            }
            string3 = xt.c.c(strC, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(xt.c.c(string3, " but future completed as timeout expired"));
        }
        throw new TimeoutException(xt.c.d(string3, " for ", string));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String h() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void i(f fVar) {
        fVar.f45762a = null;
        while (true) {
            f fVar2 = this.f45770d;
            if (fVar2 == f.f45761c) {
                return;
            }
            f fVar3 = null;
            while (fVar2 != null) {
                f fVar4 = fVar2.f45763b;
                if (fVar2.f45762a != null) {
                    fVar3 = fVar2;
                } else if (fVar3 != null) {
                    fVar3.f45763b = fVar4;
                    if (fVar3.f45762a == null) {
                    }
                } else if (!f45766g.c(this, fVar2, fVar4)) {
                }
                fVar2 = fVar4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f45768b instanceof a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f45768b != null;
    }

    public boolean j(Object obj) {
        if (obj == null) {
            obj = f45767h;
        }
        if (!f45766g.b(this, null, obj)) {
            return false;
        }
        c(this);
        return true;
    }

    public boolean k(Throwable th2) {
        th2.getClass();
        if (!f45766g.b(this, null, new b(th2))) {
            return false;
        }
        c(this);
        return true;
    }

    public final String toString() {
        String strH;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f45768b instanceof a) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                strH = h();
            } catch (RuntimeException e10) {
                strH = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strH != null && !strH.isEmpty()) {
                xt.c.j(sb2, "PENDING, info=[", strH, "]");
            } else if (isDone()) {
                a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        f fVar = f.f45761c;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f45768b;
        if (obj2 != null) {
            return f(obj2);
        }
        f fVar2 = this.f45770d;
        if (fVar2 != fVar) {
            f fVar3 = new f();
            do {
                mc mcVar = f45766g;
                mcVar.d(fVar3, fVar2);
                if (mcVar.c(this, fVar2, fVar3)) {
                    do {
                        LockSupport.park(this);
                        if (!Thread.interrupted()) {
                            obj = this.f45768b;
                        } else {
                            i(fVar3);
                            throw new InterruptedException();
                        }
                    } while (obj == null);
                    return f(obj);
                }
                fVar2 = this.f45770d;
            } while (fVar2 != fVar);
        }
        return f(this.f45768b);
    }
}
