package x20;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;
import kv.zBv.URuwyANFoMYWXf;
import lo.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class m implements h10.h, Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f44894f = Logger.getLogger(m.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f44895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f44896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f44897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w20.h f44898e;

    public m(l30.a aVar, Supplier supplier, ArrayList arrayList, w20.h hVar) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            arrayList2.add((g) obj);
        }
        g iVar = arrayList2.isEmpty() ? j.f44883b : arrayList2.size() == 1 ? (g) arrayList2.get(0) : new i(new ArrayList(arrayList2));
        this.f44895b = new h(aVar, supplier, iVar);
        this.f44896c = new e0(new uv.n(this, 20));
        this.f44898e = hVar;
        this.f44897d = iVar instanceof j;
    }

    @Override // h10.h
    public final h10.g b(String str) {
        if (this.f44897d) {
            return ((h10.h) g10.c.c(h10.d.f21527b, "io.opentelemetry.api.incubator.logs.ExtendedDefaultLoggerProvider")).b(str);
        }
        if (str.isEmpty()) {
            f44894f.fine("Logger requested without instrumentation scope name.");
            str = "unknown";
        }
        boolean z5 = false;
        return new o00.k(this.f44896c, str, z5, 17);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        shutdown().c(10L, TimeUnit.SECONDS);
    }

    @Override // h10.h
    public final h10.f get() {
        return (h10.f) this.f44896c.s(b10.a.f2064e, "noop");
    }

    public final u20.b shutdown() {
        if (this.f44895b.f44880e != null) {
            f44894f.log(Level.INFO, "Calling shutdown() multiple times.");
            return u20.b.f40805e;
        }
        h hVar = this.f44895b;
        synchronized (hVar.f44876a) {
            try {
                if (hVar.f44880e != null) {
                    return hVar.f44880e;
                }
                hVar.f44880e = hVar.f44879d.shutdown();
                return hVar.f44880e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(URuwyANFoMYWXf.yJvN);
        h hVar = this.f44895b;
        hVar.getClass();
        sb2.append(u20.c.f40811a);
        sb2.append(", resource=");
        sb2.append(hVar.f44877b);
        sb2.append(", logLimits=");
        sb2.append((b) hVar.f44878c.get());
        sb2.append(", logRecordProcessor=");
        sb2.append(hVar.f44879d);
        sb2.append(", loggerConfigurator=");
        sb2.append(this.f44898e);
        sb2.append('}');
        return sb2.toString();
    }
}
