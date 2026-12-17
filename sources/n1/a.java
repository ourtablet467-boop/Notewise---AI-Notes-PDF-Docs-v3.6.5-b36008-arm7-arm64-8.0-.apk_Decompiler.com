package n1;

import java.io.Serializable;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ThreadFactory {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f29578c;

    public /* synthetic */ a(int i11, Serializable serializable) {
        this.f29577b = i11;
        this.f29578c = serializable;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f29577b) {
            case 0:
                Thread thread = new Thread(runnable, (String) this.f29578c);
                thread.setPriority(10);
                return thread;
            case 1:
                return new Thread(runnable, (String) this.f29578c);
            default:
                AtomicInteger atomicInteger = (AtomicInteger) this.f29578c;
                Thread thread2 = new Thread(runnable);
                thread2.setName("PenEngine-GlobalThreadPool-" + atomicInteger.getAndIncrement());
                return thread2;
        }
    }
}
