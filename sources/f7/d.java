package f7;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements ThreadFactory {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicInteger f19052e = new AtomicInteger(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadGroup f19053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f19054c = new AtomicInteger(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19055d;

    public d() {
        SecurityManager securityManager = System.getSecurityManager();
        this.f19053b = securityManager == null ? Thread.currentThread().getThreadGroup() : securityManager.getThreadGroup();
        this.f19055d = "lottie-" + f19052e.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f19053b, runnable, this.f19055d + this.f19054c.getAndIncrement(), 0L);
        thread.setDaemon(false);
        thread.setPriority(10);
        return thread;
    }
}
