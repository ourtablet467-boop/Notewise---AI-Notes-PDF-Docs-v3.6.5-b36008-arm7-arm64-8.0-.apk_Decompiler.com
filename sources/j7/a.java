package j7;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ThreadFactory {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.concurrent.ThreadFactory
    public final synchronized Thread newThread(Runnable runnable) {
        Thread thread;
        try {
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
        } catch (Throwable th2) {
            throw th2;
        }
        return thread;
    }
}
