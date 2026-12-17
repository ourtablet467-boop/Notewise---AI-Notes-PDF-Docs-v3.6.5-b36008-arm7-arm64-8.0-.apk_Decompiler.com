package w10;

import java.io.Closeable;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import t2.s;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Iterable, Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f43747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f43748c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f43753h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Logger f43750e = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f43751f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f43752g = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r10.a f43749d = r10.a.f37226a;

    public a(d dVar, s sVar) {
        this.f43747b = dVar;
        this.f43748c = sVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f43751f.compareAndSet(false, true)) {
            this.f43747b.close();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        e eVar;
        synchronized (this.f43752g) {
            try {
                if (this.f43753h == null) {
                    this.f43753h = new e(this.f43747b, this.f43749d);
                }
                eVar = this.f43753h;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eVar;
    }
}
