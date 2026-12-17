package a30;

import com.huawei.hms.network.ai.a0;
import h00.d2;
import i10.s;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;
import x20.g;
import x20.n;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f77d = d.class.getSimpleName().concat("_WorkerThread");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g10.d f78e = g10.d.a(b10.d.f2069b, "processorType");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g10.d f79f = g10.d.a(b10.d.f2070c, "dropped");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f80g = d.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f81b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f82c = new AtomicBoolean(false);

    public d(f fVar, s sVar, long j11, int i11, int i12, long j12) {
        c cVar = new c(fVar, sVar, j11, i12, j12, new ArrayBlockingQueue(i11));
        this.f81b = cVar;
        String str = f77d;
        ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        AtomicInteger atomicInteger = new AtomicInteger();
        Thread threadNewThread = threadFactoryDefaultThreadFactory.newThread(cVar);
        threadNewThread.setUncaughtExceptionHandler(new d2(threadNewThread.getUncaughtExceptionHandler(), 1));
        try {
            threadNewThread.setDaemon(true);
            threadNewThread.setName(str + a0.f11194n + atomicInteger.incrementAndGet());
            threadNewThread.setContextClassLoader(null);
        } catch (SecurityException unused) {
        }
        threadNewThread.start();
    }

    @Override // x20.g
    public final void C(l10.a aVar, n nVar) {
        c cVar = this.f81b;
        ArrayBlockingQueue arrayBlockingQueue = cVar.f72j;
        if (!arrayBlockingQueue.offer(nVar)) {
            cVar.f64b.a(1L, cVar.f65c);
        } else if (arrayBlockingQueue.size() >= cVar.k.get()) {
            cVar.f73l.offer(Boolean.TRUE);
        }
    }

    @Override // x20.g
    public final u20.b L() {
        Logger logger = c.f63p;
        return this.f81b.b();
    }

    @Override // x20.g
    public final u20.b shutdown() {
        if (this.f82c.getAndSet(true)) {
            return u20.b.f40805e;
        }
        Logger logger = c.f63p;
        c cVar = this.f81b;
        cVar.getClass();
        u20.b bVar = new u20.b();
        u20.b bVarB = cVar.b();
        bVarB.f(new b(cVar, bVarB, bVar, 0));
        return bVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BatchLogRecordProcessor{logRecordExporter=");
        c cVar = this.f81b;
        sb2.append(cVar.f67e);
        sb2.append(", scheduleDelayNanos=");
        sb2.append(cVar.f68f);
        sb2.append(", maxExportBatchSize=");
        sb2.append(cVar.f69g);
        sb2.append(", exporterTimeoutNanos=");
        sb2.append(cVar.f70h);
        sb2.append('}');
        return sb2.toString();
    }
}
