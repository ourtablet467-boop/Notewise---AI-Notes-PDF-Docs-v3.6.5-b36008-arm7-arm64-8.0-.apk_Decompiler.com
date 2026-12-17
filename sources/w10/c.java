package w10;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f43758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f43759c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f43760d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference f43761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f43762f;

    public c(d dVar, ArrayList arrayList, x10.a aVar) {
        this.f43762f = dVar;
        AtomicReference atomicReference = new AtomicReference();
        this.f43761e = atomicReference;
        this.f43758b = arrayList;
        atomicReference.set(aVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f43760d.compareAndSet(false, true)) {
            ((AtomicBoolean) this.f43762f.f43767f).set(false);
            this.f43761e.set(null);
        }
    }

    public final void s() throws IOException {
        if (this.f43760d.get()) {
            return;
        }
        AtomicBoolean atomicBoolean = this.f43759c;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                x10.a aVar = (x10.a) this.f43761e.get();
                Objects.requireNonNull(aVar);
                aVar.t();
            } catch (IOException e10) {
                atomicBoolean.set(false);
                throw e10;
            }
        }
    }
}
