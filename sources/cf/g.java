package cf;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import la.y;
import la.z;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f4221c = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4220b = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f4219a = new e(this);

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final ko.h a(f fVar, long j11, Runnable runnable) {
        ScheduledFuture<?> scheduledFutureSchedule;
        if (this.f4221c.contains(fVar)) {
            j11 = 0;
        }
        System.currentTimeMillis();
        ko.h hVar = new ko.h(this, runnable);
        e eVar = this.f4219a;
        ae.q qVar = new ae.q(hVar, 8);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (eVar) {
            try {
                scheduledFutureSchedule = eVar.f4207b.schedule(qVar, j11, timeUnit);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        hVar.f26574d = scheduledFutureSchedule;
        this.f4220b.add(hVar);
        return hVar;
    }

    public final void b(Runnable runnable) {
        bf.t tVar = new bf.t(runnable, 2);
        e eVar = this.f4219a;
        eVar.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        try {
            eVar.execute(new ae.r(15, taskCompletionSource, tVar));
        } catch (RejectedExecutionException unused) {
            z.a(2, g.class.getSimpleName(), "Refused to enqueue task after panic", new Object[0]);
        }
        taskCompletionSource.getTask();
    }

    public final void c(Throwable th2) {
        this.f4219a.f4207b.shutdownNow();
        new Handler(Looper.getMainLooper()).post(new a(th2, 0));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void d() {
        Thread threadCurrentThread = Thread.currentThread();
        e eVar = this.f4219a;
        Thread thread = eVar.f4208c;
        if (thread == threadCurrentThread) {
            return;
        }
        y.a("We are running on the wrong thread. Expected to be on the AsyncQueue thread %s/%d but was %s/%d", thread.getName(), Long.valueOf(eVar.f4208c.getId()), threadCurrentThread.getName(), Long.valueOf(threadCurrentThread.getId()));
        throw null;
    }
}
