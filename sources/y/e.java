package y;

import oa.mc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends mc {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // oa.mc
    public final boolean a(g gVar, c cVar, c cVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f45769c != cVar) {
                    return false;
                }
                gVar.f45769c = cVar2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // oa.mc
    public final boolean b(g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.f45768b != obj) {
                    return false;
                }
                gVar.f45768b = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // oa.mc
    public final boolean c(g gVar, f fVar, f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f45770d != fVar) {
                    return false;
                }
                gVar.f45770d = fVar2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // oa.mc
    public final void d(f fVar, f fVar2) {
        fVar.f45763b = fVar2;
    }

    @Override // oa.mc
    public final void e(f fVar, Thread thread) {
        fVar.f45762a = thread;
    }
}
