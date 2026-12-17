package g5;

import java.util.List;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class m0 extends u0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f20112d;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public m0(c cVar) {
        l0 l0Var = new l0(this);
        k9.i iVar = new k9.i(this, 17);
        synchronized (c.f19954a) {
            try {
                if (c.f19955b == null) {
                    c.f19955b = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        f fVar = new f(iVar, new ko.q(14, c.f19955b, cVar));
        this.f20112d = fVar;
        fVar.f20010d.add(l0Var);
    }

    @Override // g5.u0
    public int a() {
        return this.f20112d.f20012f.size();
    }

    public final Object n(int i11) {
        return this.f20112d.f20012f.get(i11);
    }

    public final void o(List list) {
        this.f20112d.b(list, null);
    }

    public final void p(List list, Runnable runnable) {
        this.f20112d.b(list, runnable);
    }
}
