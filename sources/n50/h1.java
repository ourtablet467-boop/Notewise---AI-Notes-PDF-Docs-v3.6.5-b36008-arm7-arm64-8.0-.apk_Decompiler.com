package n50;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h1 extends s50.k implements p0, c1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q1 f29829e;

    @Override // n50.c1
    public final s1 b() {
        return null;
    }

    @Override // n50.p0
    public final void dispose() {
        q1 q1VarH = h();
        q1VarH.getClass();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = q1.f29869b;
            Object obj = atomicReferenceFieldUpdater.get(q1VarH);
            if (obj instanceof h1) {
                if (obj != this) {
                    return;
                }
                r0 r0Var = e0.f29809j;
                while (!atomicReferenceFieldUpdater.compareAndSet(q1VarH, obj, r0Var)) {
                    if (atomicReferenceFieldUpdater.get(q1VarH) != obj) {
                    }
                }
                return;
            }
            if (!(obj instanceof c1) || ((c1) obj).b() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = s50.k.f38966b;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof s50.q) {
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                s50.k kVar = (s50.k) obj2;
                kVar.getClass();
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = s50.k.f38968d;
                s50.q qVar = (s50.q) atomicReferenceFieldUpdater3.get(kVar);
                if (qVar == null) {
                    qVar = new s50.q(kVar);
                    atomicReferenceFieldUpdater3.set(kVar, qVar);
                }
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, qVar)) {
                        kVar.d();
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj2);
            }
        }
    }

    public f1 getParent() {
        return h();
    }

    public final q1 h() {
        q1 q1Var = this.f29829e;
        if (q1Var != null) {
            return q1Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("job");
        return null;
    }

    public abstract boolean i();

    @Override // n50.c1
    public final boolean isActive() {
        return true;
    }

    public abstract void j(Throwable th2);

    @Override // s50.k
    public final String toString() {
        return getClass().getSimpleName() + '@' + e0.m(this) + "[job@" + e0.m(h()) + ']';
    }
}
