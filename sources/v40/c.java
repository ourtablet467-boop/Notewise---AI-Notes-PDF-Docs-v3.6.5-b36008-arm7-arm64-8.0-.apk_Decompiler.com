package v40;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import n50.n;
import n50.z;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c extends a {
    private final t40.i _context;
    private transient t40.c<Object> intercepted;

    public c(t40.c cVar, t40.i iVar) {
        super(cVar);
        this._context = iVar;
    }

    @Override // t40.c
    public t40.i getContext() {
        t40.i iVar = this._context;
        Intrinsics.checkNotNull(iVar);
        return iVar;
    }

    public final t40.c<Object> intercepted() {
        t40.c<Object> cVar = this.intercepted;
        if (cVar != null) {
            return cVar;
        }
        t40.e eVar = (t40.e) getContext().get(t40.d.f39951b);
        t40.c<Object> eVar2 = eVar != null ? new s50.e((z) eVar, this) : this;
        this.intercepted = eVar2;
        return eVar2;
    }

    @Override // v40.a
    public void releaseIntercepted() {
        t40.c<Object> cVar = this.intercepted;
        if (cVar != null && cVar != this) {
            t40.g gVar = getContext().get(t40.d.f39951b);
            Intrinsics.checkNotNull(gVar);
            ((z) ((t40.e) gVar)).getClass();
            Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            s50.e eVar = (s50.e) cVar;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = s50.e.f38947i;
            while (atomicReferenceFieldUpdater.get(eVar) == s50.f.f38953b) {
            }
            Object obj = atomicReferenceFieldUpdater.get(eVar);
            n nVar = obj instanceof n ? (n) obj : null;
            if (nVar != null) {
                nVar.o();
            }
        }
        this.intercepted = b.f42147b;
    }

    public c(t40.c cVar) {
        this(cVar, cVar != null ? cVar.getContext() : null);
    }
}
