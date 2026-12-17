package z30;

import java.util.Objects;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends q30.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f47356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f47357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f47358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f47359e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f47360a;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx3.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        f47358d = iAvailableProcessors;
        c cVar = new c(new k("RxComputationShutdown"));
        f47359e = cVar;
        cVar.dispose();
        k kVar = new k("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), true);
        f47357c = kVar;
        b bVar = new b(0, kVar);
        f47356b = bVar;
        for (c cVar2 : bVar.f47354b) {
            cVar2.dispose();
        }
    }

    public d() {
        b bVar = f47356b;
        AtomicReference atomicReference = new AtomicReference(bVar);
        this.f47360a = atomicReference;
        b bVar2 = new b(f47358d, f47357c);
        while (!atomicReference.compareAndSet(bVar, bVar2)) {
            if (atomicReference.get() != bVar) {
                c[] cVarArr = bVar2.f47354b;
                for (c cVar : cVarArr) {
                    cVar.dispose();
                }
                return;
            }
        }
    }

    @Override // q30.d
    public final q30.c a() {
        c cVar;
        b bVar = (b) this.f47360a.get();
        int i11 = bVar.f47353a;
        if (i11 == 0) {
            cVar = f47359e;
        } else {
            c[] cVarArr = bVar.f47354b;
            long j11 = bVar.f47355c;
            bVar.f47355c = 1 + j11;
            cVar = cVarArr[(int) (j11 % ((long) i11))];
        }
        return new a(cVar);
    }

    @Override // q30.d
    public final r30.b b(Runnable runnable, long j11, TimeUnit timeUnit) {
        c cVar;
        Future future;
        b bVar = (b) this.f47360a.get();
        int i11 = bVar.f47353a;
        if (i11 == 0) {
            cVar = f47359e;
        } else {
            c[] cVarArr = bVar.f47354b;
            long j12 = bVar.f47355c;
            bVar.f47355c = 1 + j12;
            cVar = cVarArr[(int) (j12 % ((long) i11))];
        }
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = cVar.f47382b;
        Objects.requireNonNull(runnable, "run is null");
        l lVar = new l(runnable);
        try {
            Future futureSubmit = j11 <= 0 ? scheduledThreadPoolExecutor.submit(lVar) : scheduledThreadPoolExecutor.schedule(lVar, j11, timeUnit);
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
