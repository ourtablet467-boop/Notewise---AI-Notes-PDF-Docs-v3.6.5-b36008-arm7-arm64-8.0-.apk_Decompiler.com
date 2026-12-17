package l10;

import java.lang.ref.Reference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends m10.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f26913e;

    public h(ConcurrentHashMap concurrentHashMap) {
        super(false, concurrentHashMap);
        this.f26913e = concurrentHashMap;
        Thread thread = new Thread(this);
        thread.setName("weak-ref-cleaner-strictcontextstorage");
        thread.setPriority(1);
        thread.setDaemon(true);
        thread.setContextClassLoader(null);
        thread.start();
    }

    @Override // m10.b, java.lang.Runnable
    public final void run() {
        while (!Thread.interrupted()) {
            try {
                Reference referenceRemove = remove();
                g gVar = referenceRemove != null ? (g) this.f26913e.remove(referenceRemove) : null;
                if (gVar != null && !gVar.f26912e) {
                    j.f26917c.log(Level.SEVERE, "Scope garbage collected before being closed.", (Throwable) j.i(gVar));
                }
            } catch (InterruptedException unused) {
                return;
            }
        }
    }
}
