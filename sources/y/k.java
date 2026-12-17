package y;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k implements ListenableFuture {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f45776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f45777c = new j(this);

    public k(h hVar) {
        this.f45776b = new WeakReference(hVar);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        h hVar = (h) this.f45776b.get();
        boolean zCancel = this.f45777c.cancel(z5);
        if (zCancel && hVar != null) {
            hVar.f45771a = null;
            hVar.f45772b = null;
            hVar.f45773c.j(null);
        }
        return zCancel;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void d(Runnable runnable, Executor executor) {
        this.f45777c.d(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f45777c.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f45777c.f45768b instanceof a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f45777c.isDone();
    }

    public final String toString() {
        return this.f45777c.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j11, TimeUnit timeUnit) {
        return this.f45777c.get(j11, timeUnit);
    }
}
