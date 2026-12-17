package qq;

import com.google.common.util.concurrent.c0;
import com.google.common.util.concurrent.j0;
import com.google.common.util.concurrent.k0;
import com.google.common.util.concurrent.y;
import na.hd;
import p9.e0;
import uc.l1;
import uc.z3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f36883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k0 f36884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36885c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l1 f36886d = z3.f41363i;

    public e(j0 j0Var, k0 k0Var) {
        this.f36883a = j0Var;
        this.f36884b = k0Var;
        a();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a() {
        xg.e eVar;
        synchronized (xg.e.class) {
            try {
                eVar = (xg.e) yg.g.c().a(xg.e.class);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        jf.b bVar = (jf.b) eVar.f45257a.get(eh.b.class);
        e0.g(bVar);
        y yVarC = y.C(hd.c(((zg.c) bVar.get()).a()));
        a aVar = new a(this, 0);
        j0 j0Var = this.f36883a;
        hd.b(c0.b(c0.j(yVarC, aVar, j0Var), Throwable.class, new a(this, 1), j0Var), "Failed to refresh isModelDownloaded", new Object[0]);
    }
}
