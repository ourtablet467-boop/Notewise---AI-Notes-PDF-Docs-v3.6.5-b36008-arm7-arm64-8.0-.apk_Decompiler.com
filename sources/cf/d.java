package cf;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadFactory;
import la.y;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable, ThreadFactory {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CountDownLatch f4204b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f4205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f4206d;

    public d(e eVar) {
        this.f4206d = eVar;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        y.b(this.f4205c == null, "Only one thread may be created in an AsyncQueue.", new Object[0]);
        this.f4205c = runnable;
        this.f4204b.countDown();
        return this.f4206d.f4208c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f4204b.await();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
        this.f4205c.run();
    }
}
