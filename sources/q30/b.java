package q30;

import la.q;
import z30.j;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements r30.b, Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Runnable f36153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f36154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Thread f36155d;

    public b(Runnable runnable, c cVar) {
        this.f36153b = runnable;
        this.f36154c = cVar;
    }

    @Override // r30.b
    public final void dispose() {
        if (this.f36155d == Thread.currentThread()) {
            c cVar = this.f36154c;
            if (cVar instanceof j) {
                j jVar = (j) cVar;
                if (jVar.f47383c) {
                    return;
                }
                jVar.f47383c = true;
                jVar.f47382b.shutdown();
                return;
            }
        }
        this.f36154c.dispose();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f36155d = Thread.currentThread();
        try {
            this.f36153b.run();
            dispose();
            this.f36155d = null;
        } catch (Throwable th2) {
            try {
                q.a(th2);
                throw th2;
            } catch (Throwable th3) {
                dispose();
                this.f36155d = null;
                throw th3;
            }
        }
    }
}
