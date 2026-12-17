package z30;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class j extends q30.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f47382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f47383c;

    public j(ThreadFactory threadFactory) {
        boolean z5 = n.f47398a;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, threadFactory);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(n.f47398a);
        this.f47382b = scheduledThreadPoolExecutor;
    }

    @Override // q30.c
    public final r30.b a(q30.b bVar, long j11, TimeUnit timeUnit) {
        return this.f47383c ? u30.c.f40822b : b(bVar, j11, timeUnit, null);
    }

    public final m b(Runnable runnable, long j11, TimeUnit timeUnit, r30.a aVar) {
        m mVar = new m(runnable, aVar);
        if (aVar != null && !aVar.a(mVar)) {
            return mVar;
        }
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f47382b;
        try {
            mVar.a(j11 <= 0 ? scheduledThreadPoolExecutor.submit((Callable) mVar) : scheduledThreadPoolExecutor.schedule((Callable) mVar, j11, timeUnit));
            return mVar;
        } catch (RejectedExecutionException e10) {
            if (aVar != null) {
                aVar.c(mVar);
            }
            la.q.a(e10);
            return mVar;
        }
    }

    @Override // r30.b
    public final void dispose() {
        if (this.f47383c) {
            return;
        }
        this.f47383c = true;
        this.f47382b.shutdownNow();
    }
}
