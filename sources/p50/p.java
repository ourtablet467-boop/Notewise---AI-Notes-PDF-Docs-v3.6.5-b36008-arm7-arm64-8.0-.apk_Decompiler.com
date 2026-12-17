package p50;

import g60.v;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.JobCancellationException;
import n50.e0;
import n50.q1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class p extends n50.a implements q, i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f34335e;

    public p(t40.i iVar, e eVar) {
        super(iVar, true, true);
        this.f34335e = eVar;
    }

    @Override // n50.a
    public final void W(Throwable th2, boolean z5) throws IllegalAccessException, InvocationTargetException {
        if (this.f34335e.k(th2, false) || z5) {
            return;
        }
        e0.p(th2, this.f29772d);
    }

    @Override // n50.a
    public final void X(Object obj) {
        this.f34335e.j(null);
    }

    public final void Z(h5.b bVar) {
        e eVar = this.f34335e;
        eVar.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e.k;
        while (!atomicReferenceFieldUpdater.compareAndSet(eVar, null, bVar)) {
            if (atomicReferenceFieldUpdater.get(eVar) != null) {
                while (true) {
                    Object obj = atomicReferenceFieldUpdater.get(eVar);
                    v vVar = g.f34320q;
                    if (obj != vVar) {
                        if (obj == g.f34321r) {
                            throw new IllegalStateException("Another handler was already registered and successfully invoked");
                        }
                        throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
                    }
                    v vVar2 = g.f34321r;
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(eVar, vVar, vVar2)) {
                            bVar.invoke(eVar.p());
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(eVar) == vVar);
                }
            }
        }
    }

    @Override // p50.s
    public final Object b(t40.c cVar) {
        return this.f34335e.b(cVar);
    }

    @Override // p50.t
    public final Object c(Object obj, t40.c cVar) {
        return this.f34335e.c(obj, cVar);
    }

    @Override // n50.q1, n50.f1
    public final void cancel(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(o(), null, this);
        }
        m(cancellationException);
    }

    @Override // p50.s
    public final Object e() {
        return this.f34335e.e();
    }

    @Override // p50.s
    public final Object f(r50.n nVar) {
        e eVar = this.f34335e;
        eVar.getClass();
        Object objB = e.B(eVar, nVar);
        u40.a aVar = u40.a.f40975b;
        return objB;
    }

    @Override // p50.t
    public final Object g(Object obj) {
        return this.f34335e.g(obj);
    }

    @Override // p50.s
    public final b iterator() {
        e eVar = this.f34335e;
        eVar.getClass();
        return new b(eVar);
    }

    @Override // n50.q1
    public final void m(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        CancellationException cancellationExceptionT = q1.T(this, cancellationException);
        this.f34335e.k(cancellationExceptionT, true);
        l(cancellationExceptionT);
    }
}
