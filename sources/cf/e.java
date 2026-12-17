package cf;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Thread f4208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f4209d;

    public e(g gVar) {
        this.f4209d = gVar;
        d dVar = new d(this);
        Thread threadNewThread = Executors.defaultThreadFactory().newThread(dVar);
        this.f4208c = threadNewThread;
        threadNewThread.setName("FirestoreWorker");
        threadNewThread.setDaemon(true);
        threadNewThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: cf.b
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th2) {
                this.f4202a.f4209d.c(th2);
            }
        });
        c cVar = new c(this, dVar);
        this.f4207b = cVar;
        cVar.setKeepAliveTime(3L, TimeUnit.SECONDS);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        try {
            this.f4207b.execute(runnable);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
