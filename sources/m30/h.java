package m30;

import j10.l;
import java.io.Closeable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;
import lo.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements l, Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f28364e = Logger.getLogger(h.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f28365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f28366c = new e0(new at.b(this, 29));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w20.h f28367d;

    public h(u20.c cVar, c cVar2, l30.a aVar, Supplier supplier, n30.d dVar, List list, w20.h hVar) {
        this.f28365b = new k(cVar, cVar2, aVar, supplier, dVar, list);
        this.f28367d = hVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        shutdown().c(10L, TimeUnit.SECONDS);
    }

    @Override // j10.l
    public final j10.k get() {
        return (j10.k) this.f28366c.s(b10.a.f2064e, "noop");
    }

    public final u20.b shutdown() {
        if (this.f28365b.f28383h != null) {
            f28364e.log(Level.INFO, "Calling shutdown() multiple times.");
            return u20.b.f40805e;
        }
        k kVar = this.f28365b;
        synchronized (kVar.f28376a) {
            try {
                if (kVar.f28383h != null) {
                    return kVar.f28383h;
                }
                kVar.f28383h = kVar.f28382g.shutdown();
                return kVar.f28383h;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SdkTracerProvider{clock=");
        k kVar = this.f28365b;
        sb2.append(kVar.f28377b);
        sb2.append(", idGenerator=");
        sb2.append(kVar.f28378c);
        sb2.append(", resource=");
        sb2.append(kVar.f28379d);
        sb2.append(", spanLimitsSupplier=");
        sb2.append((a) kVar.f28380e.get());
        sb2.append(", sampler=");
        sb2.append(kVar.f28381f);
        sb2.append(", spanProcessor=");
        sb2.append(kVar.f28382g);
        sb2.append(", tracerConfigurator=");
        sb2.append(this.f28367d);
        sb2.append('}');
        return sb2.toString();
    }
}
