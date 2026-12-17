package z30;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends AtomicLong implements ThreadFactory {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f47385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f47386d;

    public k(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.f47384b + '-' + incrementAndGet();
        Thread fVar = this.f47386d ? new aa.f(runnable, str) : new Thread(runnable, str);
        fVar.setPriority(this.f47385c);
        fVar.setDaemon(true);
        return fVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return a2.b.k(new StringBuilder("RxThreadFactory["), this.f47384b, "]");
    }

    public k(String str, int i11, boolean z5) {
        this.f47384b = str;
        this.f47385c = i11;
        this.f47386d = z5;
    }
}
