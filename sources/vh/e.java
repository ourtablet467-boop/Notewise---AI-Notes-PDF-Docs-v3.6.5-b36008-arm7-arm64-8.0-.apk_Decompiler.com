package vh;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wh.c f43263a = new wh.c();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(Exception exc) {
        wh.c cVar = this.f43263a;
        synchronized (cVar.f44276a) {
            try {
                if (!cVar.f44277b) {
                    cVar.f44277b = true;
                    cVar.f44279d = exc;
                    cVar.f44276a.notifyAll();
                    cVar.f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void b(Object obj) {
        wh.c cVar = this.f43263a;
        synchronized (cVar.f44276a) {
            try {
                if (!cVar.f44277b) {
                    cVar.f44277b = true;
                    cVar.f44278c = obj;
                    cVar.f44276a.notifyAll();
                    cVar.f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
