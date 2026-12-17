package g9;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends Thread {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f20412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f20413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CountDownLatch f20414d = new CountDownLatch(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20415e = false;

    public d(b bVar, long j11) {
        this.f20412b = new WeakReference(bVar);
        this.f20413c = j11;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        b bVar;
        WeakReference weakReference = this.f20412b;
        try {
            if (!this.f20414d.await(this.f20413c, TimeUnit.MILLISECONDS) && (bVar = (b) weakReference.get()) != null) {
                bVar.b();
                this.f20415e = true;
            }
        } catch (InterruptedException unused) {
            b bVar2 = (b) weakReference.get();
            if (bVar2 != null) {
                bVar2.b();
                this.f20415e = true;
            }
        }
    }
}
