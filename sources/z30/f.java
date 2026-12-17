package z30;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends q30.c implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f47368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f47369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f47370e = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r30.a f47367b = new r30.a(0);

    public f(e eVar) {
        g gVar;
        g gVar2;
        this.f47368c = eVar;
        if (eVar.f47363d.f37639c) {
            gVar2 = h.f47376f;
        } else {
            do {
                if (eVar.f47362c.isEmpty()) {
                    gVar = new g(eVar.f47366g);
                    eVar.f47363d.a(gVar);
                    break;
                }
                gVar = (g) eVar.f47362c.poll();
            } while (gVar == null);
            gVar2 = gVar;
        }
        this.f47369d = gVar2;
    }

    @Override // q30.c
    public final r30.b a(q30.b bVar, long j11, TimeUnit timeUnit) {
        return this.f47367b.f37639c ? u30.c.f40822b : this.f47369d.b(bVar, j11, timeUnit, this.f47367b);
    }

    @Override // r30.b
    public final void dispose() {
        if (this.f47370e.compareAndSet(false, true)) {
            this.f47367b.dispose();
            if (h.f47377g) {
                this.f47369d.b(this, 0L, TimeUnit.NANOSECONDS, null);
                return;
            }
            e eVar = this.f47368c;
            eVar.getClass();
            long jNanoTime = System.nanoTime() + eVar.f47361b;
            g gVar = this.f47369d;
            gVar.f47371d = jNanoTime;
            eVar.f47362c.offer(gVar);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f47368c;
        eVar.getClass();
        long jNanoTime = System.nanoTime() + eVar.f47361b;
        g gVar = this.f47369d;
        gVar.f47371d = jNanoTime;
        eVar.f47362c.offer(gVar);
    }
}
