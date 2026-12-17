package w20;

import com.google.common.util.concurrent.p0;
import com.huawei.hms.network.ai.a0;
import h00.d2;
import io.ably.lib.platform.Oq.tgIawRYiTG;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements ThreadFactory {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f43787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f43788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicInteger f43789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThreadFactory f43790e;

    public d(int i11) {
        this.f43787b = i11;
        switch (i11) {
            case 1:
                this.f43789d = new AtomicInteger();
                this.f43790e = Executors.defaultThreadFactory();
                this.f43788c = "GAC_Executor";
                break;
            default:
                ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
                this.f43789d = new AtomicInteger();
                this.f43788c = "okhttp-dispatch";
                this.f43790e = threadFactoryDefaultThreadFactory;
                break;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f43787b) {
            case 0:
                Thread threadNewThread = this.f43790e.newThread(runnable);
                threadNewThread.setUncaughtExceptionHandler(new d2(threadNewThread.getUncaughtExceptionHandler(), 1));
                try {
                    threadNewThread.setDaemon(true);
                    threadNewThread.setName(this.f43788c + a0.f11194n + this.f43789d.incrementAndGet());
                    threadNewThread.setContextClassLoader(null);
                    break;
                } catch (SecurityException unused) {
                }
                return threadNewThread;
            default:
                Thread threadNewThread2 = this.f43790e.newThread(new p0(4, runnable));
                int andIncrement = this.f43789d.getAndIncrement();
                int length = String.valueOf(andIncrement).length();
                String str = this.f43788c;
                StringBuilder sb2 = new StringBuilder(str.length() + 1 + length + 1);
                sb2.append(str);
                sb2.append("[");
                sb2.append(andIncrement);
                sb2.append(tgIawRYiTG.sEHsccnWNweh);
                threadNewThread2.setName(sb2.toString());
                return threadNewThread2;
        }
    }
}
