package h6;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import la.u9;
import oa.nc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    private Context mAppContext;
    private final AtomicInteger mStopReason = new AtomicInteger(-256);
    private boolean mUsed;
    private WorkerParameters mWorkerParams;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public y(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.f1309f;
    }

    public ListenableFuture getForegroundInfoAsync() {
        return nc.a(new d5.d(18));
    }

    public final UUID getId() {
        return this.mWorkerParams.f1304a;
    }

    public final j getInputData() {
        return this.mWorkerParams.f1305b;
    }

    public final Network getNetwork() {
        return (Network) this.mWorkerParams.f1307d.f26575e;
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.f1308e;
    }

    public final int getStopReason() {
        return this.mStopReason.get();
    }

    public final Set<String> getTags() {
        return this.mWorkerParams.f1306c;
    }

    public r6.a getTaskExecutor() {
        return this.mWorkerParams.f1311h;
    }

    public final List<String> getTriggeredContentAuthorities() {
        return (List) this.mWorkerParams.f1307d.f26573c;
    }

    public final List<Uri> getTriggeredContentUris() {
        return (List) this.mWorkerParams.f1307d.f26574d;
    }

    public n0 getWorkerFactory() {
        return this.mWorkerParams.f1312i;
    }

    public final boolean isStopped() {
        return this.mStopReason.get() != -256;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public void onStopped() {
    }

    public final ListenableFuture<Void> setForegroundAsync(p pVar) {
        q6.n nVar = this.mWorkerParams.k;
        Context applicationContext = getApplicationContext();
        return u9.a((h5.n0) nVar.f36650a.f27938d, "setForegroundAsync", new mm.c(1, nVar, getId(), pVar, applicationContext));
    }

    public ListenableFuture<Void> setProgressAsync(j jVar) {
        q6.o oVar = this.mWorkerParams.f1313j;
        getApplicationContext();
        return u9.a((h5.n0) oVar.f36654b.f27938d, "updateProgress", new h5.a(oVar, getId(), jVar, 4));
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract ListenableFuture startWork();

    public final void stop(int i11) {
        if (this.mStopReason.compareAndSet(-256, i11)) {
            onStopped();
        }
    }
}
