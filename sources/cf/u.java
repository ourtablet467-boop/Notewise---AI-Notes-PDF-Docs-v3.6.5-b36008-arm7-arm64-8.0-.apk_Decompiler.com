package cf;

import android.os.AsyncTask;
import com.google.android.gms.internal.mlkit_vision_digital_ink.la;
import com.google.common.util.concurrent.x;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.Semaphore;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f4254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f4255d;

    public /* synthetic */ u(Executor executor, Object obj, int i11) {
        this.f4253b = i11;
        this.f4254c = executor;
        this.f4255d = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f4253b) {
            case 0:
                if (!((Semaphore) this.f4255d).tryAcquire()) {
                    runnable.run();
                } else {
                    try {
                        this.f4254c.execute(new ae.r(18, this, runnable));
                    } catch (RejectedExecutionException unused) {
                        runnable.run();
                        return;
                    }
                }
                break;
            case 1:
                Executor executor = this.f4254c;
                la laVar = (la) this.f4255d;
                try {
                    executor.execute(runnable);
                } catch (RejectedExecutionException e10) {
                    laVar.o(e10);
                    return;
                }
                break;
            case 2:
                try {
                    this.f4254c.execute(runnable);
                } catch (RejectedExecutionException e11) {
                    ((x) this.f4255d).y(e11);
                    return;
                }
                break;
            default:
                this.f4254c.execute(runnable);
                break;
        }
    }

    public u() {
        this.f4253b = 0;
        Executor executor = AsyncTask.THREAD_POOL_EXECUTOR;
        this.f4255d = new Semaphore(4);
        this.f4254c = executor;
    }
}
