package h40;

import java.io.File;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends ThreadPoolExecutor implements AutoCloseable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f21802c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReentrantLock f21803b;

    static {
        int iAvailableProcessors = 0;
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new a(Pattern.compile("cpu[0-9]+")));
            if (fileArrListFiles != null) {
                iAvailableProcessors = fileArrListFiles.length;
            }
        } catch (SecurityException unused) {
        }
        if (iAvailableProcessors <= 0) {
            iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        }
        f21802c = iAvailableProcessors > 0 ? 1 + (iAvailableProcessors * 2) : 1;
    }

    public b(int i11, int i12) {
        super(i11, i12, 0L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue(100));
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f21803b = reentrantLock;
        reentrantLock.newCondition();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        ReentrantLock reentrantLock = this.f21803b;
        reentrantLock.lock();
        reentrantLock.unlock();
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        boolean zIsTerminated;
        if (this == ForkJoinPool.commonPool() || (zIsTerminated = isTerminated())) {
            return;
        }
        shutdown();
        boolean z5 = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z5) {
                    shutdownNow();
                    z5 = true;
                }
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
    }
}
