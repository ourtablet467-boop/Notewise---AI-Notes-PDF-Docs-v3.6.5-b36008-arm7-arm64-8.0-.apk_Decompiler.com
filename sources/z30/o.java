package z30;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends q30.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f47399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r30.a f47400c = new r30.a(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f47401d;

    public o(ScheduledExecutorService scheduledExecutorService) {
        this.f47399b = scheduledExecutorService;
    }

    @Override // q30.c
    public final r30.b a(q30.b bVar, long j11, TimeUnit timeUnit) {
        u30.c cVar = u30.c.f40822b;
        if (this.f47401d) {
            return cVar;
        }
        m mVar = new m(bVar, this.f47400c);
        this.f47400c.a(mVar);
        try {
            mVar.a(j11 <= 0 ? this.f47399b.submit((Callable) mVar) : this.f47399b.schedule((Callable) mVar, j11, timeUnit));
            return mVar;
        } catch (RejectedExecutionException e10) {
            dispose();
            la.q.a(e10);
            return cVar;
        }
    }

    @Override // r30.b
    public final void dispose() {
        if (this.f47401d) {
            return;
        }
        this.f47401d = true;
        this.f47400c.dispose();
    }
}
