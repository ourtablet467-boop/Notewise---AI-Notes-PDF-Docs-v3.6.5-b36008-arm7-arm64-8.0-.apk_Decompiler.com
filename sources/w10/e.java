package w10;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f43770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r10.a f43771c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f43773e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Logger f43772d = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f43774f = false;

    public e(d dVar, r10.a aVar) {
        this.f43770b = dVar;
        this.f43771c = aVar;
    }

    public final synchronized boolean a() {
        try {
            try {
                c cVar = this.f43773e;
                if (cVar != null) {
                    if (!this.f43774f) {
                        return true;
                    }
                    cVar.s();
                    this.f43773e.close();
                    this.f43773e = null;
                }
                this.f43774f = false;
                d dVar = this.f43770b;
                r10.a aVar = this.f43771c;
                if (((AtomicBoolean) dVar.f43767f).get()) {
                    throw new IllegalStateException("You must close any previous ReadableResult before requesting a new one");
                }
                c cVarB = dVar.b(aVar, 1);
                if (cVarB != null) {
                    this.f43773e = cVarB;
                    return true;
                }
                return false;
            } catch (IOException e10) {
                this.f43772d.log(Level.SEVERE, "Error reading from storage", (Throwable) e10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.util.Iterator
    public final synchronized boolean hasNext() {
        if (((AtomicBoolean) this.f43770b.f43766e).get()) {
            return false;
        }
        return a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        synchronized (this) {
            if (((AtomicBoolean) this.f43770b.f43766e).get()) {
                return null;
            }
            if (!a()) {
                return null;
            }
            this.f43774f = true;
            c cVar = this.f43773e;
            Objects.requireNonNull(cVar);
            return cVar.f43758b;
        }
    }

    @Override // java.util.Iterator
    public final synchronized void remove() {
        c cVar = this.f43773e;
        if (cVar != null) {
            try {
                cVar.s();
            } catch (IOException e10) {
                this.f43772d.log(Level.SEVERE, "Error deleting stored item", (Throwable) e10);
            }
        }
    }
}
