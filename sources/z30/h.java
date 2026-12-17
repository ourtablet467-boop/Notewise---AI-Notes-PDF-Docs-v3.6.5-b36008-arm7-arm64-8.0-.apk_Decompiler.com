package z30;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends q30.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f47372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f47373c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f47376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f47377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f47378h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f47379a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TimeUnit f47375e = TimeUnit.SECONDS;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f47374d = Long.getLong("rx3.io-keep-alive-time", 60).longValue();

    static {
        g gVar = new g(new k("RxCachedThreadSchedulerShutdown"));
        f47376f = gVar;
        gVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        k kVar = new k("RxCachedThreadScheduler", iMax, false);
        f47372b = kVar;
        f47373c = new k("RxCachedWorkerPoolEvictor", iMax, false);
        f47377g = Boolean.getBoolean("rx3.io-scheduled-release");
        e eVar = new e(0L, null, kVar);
        f47378h = eVar;
        eVar.f47363d.dispose();
        ScheduledFuture scheduledFuture = eVar.f47365f;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = eVar.f47364e;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public h() {
        e eVar = f47378h;
        AtomicReference atomicReference = new AtomicReference(eVar);
        this.f47379a = atomicReference;
        e eVar2 = new e(f47374d, f47375e, f47372b);
        while (!atomicReference.compareAndSet(eVar, eVar2)) {
            if (atomicReference.get() != eVar) {
                eVar2.f47363d.dispose();
                ScheduledFuture scheduledFuture = eVar2.f47365f;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                ScheduledExecutorService scheduledExecutorService = eVar2.f47364e;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                    return;
                }
                return;
            }
        }
    }

    @Override // q30.d
    public final q30.c a() {
        return new f((e) this.f47379a.get());
    }
}
