package c30;

import bt.d0;
import java.io.Closeable;
import java.time.Clock;
import java.time.Instant;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import lo.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class v implements i10.s, Closeable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Logger f4009i = Logger.getLogger(v.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f4010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f4011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f4012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j30.b f4013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e0 f4014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f4015g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w20.h f4016h;

    public v(List list, IdentityHashMap identityHashMap, List list2, l30.a aVar, h30.a aVar2, w20.h hVar) {
        Instant instant = Clock.systemUTC().instant();
        long nanos = TimeUnit.SECONDS.toNanos(instant.getEpochSecond()) + ((long) instant.getNano());
        this.f4010b = list;
        List list3 = (List) identityHashMap.entrySet().stream().map(new u(0, list)).collect(Collectors.toList());
        this.f4011c = list3;
        this.f4012d = list2;
        this.f4013e = new j30.b(aVar, nanos, aVar2);
        this.f4014f = new e0(new at.b(this, 13));
        this.f4016h = hVar;
        Iterator it = list3.iterator();
        if (it.hasNext()) {
            i30.a aVar3 = (i30.a) it.next();
            new ArrayList(list2).add(new vf.b(5));
            aVar3.getClass();
            throw null;
        }
    }

    @Override // i10.s
    public final i10.r b(String str) {
        if (this.f4011c.isEmpty()) {
            return i10.h.f22892b.b(str);
        }
        if (str == null || str.isEmpty()) {
            f4009i.fine("Meter requested without instrumentation scope name.");
            str = "unknown";
        }
        return new gf.h(3, this.f4014f, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        shutdown().c(10L, TimeUnit.SECONDS);
    }

    public final u20.b shutdown() {
        if (!this.f4015g.compareAndSet(false, true)) {
            f4009i.info("Multiple close calls");
            return u20.b.f40805e;
        }
        List list = this.f4011c;
        if (list.isEmpty()) {
            return u20.b.f40805e;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return u20.b.d(arrayList);
        }
        ((i30.a) it.next()).getClass();
        throw null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SdkMeterProvider{clock=");
        j30.b bVar = this.f4013e;
        bVar.getClass();
        sb2.append(u20.c.f40811a);
        sb2.append(", resource=");
        sb2.append(bVar.f24683a);
        sb2.append(", metricReaders=");
        sb2.append(this.f4011c.stream().map(new d0(11)).collect(Collectors.toList()));
        sb2.append(", metricProducers=");
        sb2.append(this.f4012d);
        sb2.append(", views=");
        sb2.append(this.f4010b);
        sb2.append(", meterConfigurator=");
        sb2.append(this.f4016h);
        sb2.append("}");
        return sb2.toString();
    }
}
