package c30;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class w implements AutoCloseable, i10.t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f4017f = Logger.getLogger(w.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f4019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j30.c f4020d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w20.l f4018b = new w20.l(f4017f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f4021e = new AtomicBoolean(false);

    public w(t tVar, j30.c cVar) {
        this.f4019c = tVar;
        this.f4020d = cVar;
    }

    @Override // java.lang.AutoCloseable, i10.t
    public final void close() {
        if (this.f4021e.compareAndSet(false, true)) {
            t tVar = this.f4019c;
            j30.c cVar = this.f4020d;
            synchronized (tVar.f4002a) {
                tVar.f4003b.remove(cVar);
            }
            return;
        }
        this.f4018b.a(Level.WARNING, this.f4020d + " has called close() multiple times.", null);
    }

    public final String toString() {
        return "SdkObservableInstrument{callback=" + this.f4020d + "}";
    }
}
