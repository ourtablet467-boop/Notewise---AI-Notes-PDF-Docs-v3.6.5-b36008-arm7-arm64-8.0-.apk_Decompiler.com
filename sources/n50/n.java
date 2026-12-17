package n50;

import com.huawei.hms.network.embedded.c4;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletionHandlerException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class n extends l0 implements l, v40.d, h2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f29853g = AtomicIntegerFieldUpdater.newUpdater(n.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f29854h = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f29855i = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t40.c f29856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t40.i f29857f;

    public n(int i11, t40.c cVar) {
        super(i11);
        this.f29856e = cVar;
        this.f29857f = cVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = b.f29779a;
    }

    public static Object E(v1 v1Var, Object obj, int i11, d50.c cVar) {
        if (obj instanceof w) {
            return obj;
        }
        if (i11 != 1 && i11 != 2) {
            return obj;
        }
        if (cVar != null || (v1Var instanceof k)) {
            return new v(obj, v1Var instanceof k ? (k) v1Var : null, cVar, (Throwable) null, 16);
        }
        return obj;
    }

    public static void y(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public final void B() {
        t40.c cVar = this.f29856e;
        Throwable th2 = null;
        s50.e eVar = cVar instanceof s50.e ? (s50.e) cVar : null;
        if (eVar != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = s50.e.f38947i;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(eVar);
                g60.v vVar = s50.f.f38953b;
                if (obj != vVar) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(eVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(eVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th2 = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(eVar, vVar, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(eVar) == vVar);
            }
            if (th2 == null) {
                return;
            }
            o();
            n(th2);
        }
    }

    public final void C(Object obj, int i11, d50.c cVar) throws IllegalAccessException, InvocationTargetException {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f29854h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof v1)) {
                if (obj2 instanceof o) {
                    o oVar = (o) obj2;
                    if (o.f29861c.compareAndSet(oVar, 0, 1)) {
                        if (cVar != null) {
                            l(cVar, oVar.f29888a, obj);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object objE = E((v1) obj2, obj, i11, cVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objE)) {
                    if (!x()) {
                        o();
                    }
                    p(i11);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    public final void D(z zVar) {
        t40.c cVar = this.f29856e;
        s50.e eVar = cVar instanceof s50.e ? (s50.e) cVar : null;
        C(o40.w.f31517a, (eVar != null ? eVar.f38948e : null) == zVar ? 4 : this.f29844d, null);
    }

    public final g60.v F(Object obj, d50.c cVar) {
        g60.v vVar = e0.f29800a;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f29854h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof v1)) {
                return null;
            }
            Object objE = E((v1) obj2, obj, this.f29844d, cVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objE)) {
                    if (!x()) {
                        o();
                    }
                    return vVar;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // n50.l
    public final g60.v a(Object obj, d50.c cVar) {
        return F(obj, cVar);
    }

    @Override // n50.h2
    public final void b(s50.t tVar, int i11) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i12;
        do {
            atomicIntegerFieldUpdater = f29853g;
            i12 = atomicIntegerFieldUpdater.get(this);
            if ((i12 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i12, ((i12 >> 29) << 29) + i11));
        w(tVar);
    }

    @Override // n50.l0
    public final void c(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f29854h;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof v1) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof w) {
                return;
            }
            if (!(obj instanceof v)) {
                cancellationException2 = cancellationException;
                v vVar = new v(obj, (k) null, (d50.c) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, vVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            v vVar2 = (v) obj;
            if (vVar2.f29885e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            v vVarA = v.a(vVar2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, vVarA)) {
                    k kVar = vVar2.f29882b;
                    if (kVar != null) {
                        k(kVar, cancellationException);
                    }
                    d50.c cVar = vVar2.f29883c;
                    if (cVar != null) {
                        l(cVar, cancellationException, vVar2.f29881a);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
            cancellationException2 = cancellationException;
            cancellationException = cancellationException2;
        }
    }

    @Override // n50.l
    public final void d(Object obj, d50.c cVar) throws IllegalAccessException, InvocationTargetException {
        C(obj, this.f29844d, cVar);
    }

    @Override // n50.l0
    public final t40.c e() {
        return this.f29856e;
    }

    @Override // n50.l0
    public final Throwable f(Object obj) {
        Throwable thF = super.f(obj);
        if (thF != null) {
            return thF;
        }
        return null;
    }

    @Override // n50.l0
    public final Object g(Object obj) {
        return obj instanceof v ? ((v) obj).f29881a : obj;
    }

    @Override // v40.d
    public final v40.d getCallerFrame() {
        t40.c cVar = this.f29856e;
        if (cVar instanceof v40.d) {
            return (v40.d) cVar;
        }
        return null;
    }

    @Override // t40.c
    public final t40.i getContext() {
        return this.f29857f;
    }

    @Override // n50.l
    public final void h(Object obj) {
        p(this.f29844d);
    }

    @Override // n50.l0
    public final Object j() {
        return f29854h.get(this);
    }

    public final void k(k kVar, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        try {
            kVar.a(th2);
        } catch (Throwable th3) {
            e0.p(new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th3), this.f29857f);
        }
    }

    public final void l(d50.c cVar, Throwable th2, Object obj) throws IllegalAccessException, InvocationTargetException {
        t40.i iVar = this.f29857f;
        try {
            cVar.invoke(th2, obj, iVar);
        } catch (Throwable th3) {
            e0.p(new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th3), iVar);
        }
    }

    public final void m(s50.t tVar, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        t40.i iVar = this.f29857f;
        int i11 = f29853g.get(this) & 536870911;
        if (i11 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            tVar.h(i11, iVar);
        } catch (Throwable th3) {
            e0.p(new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th3), iVar);
        }
    }

    public final boolean n(Throwable th2) throws IllegalAccessException, InvocationTargetException {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f29854h;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof v1)) {
                return false;
            }
            o oVar = new o(this, th2, (obj instanceof k) || (obj instanceof s50.t));
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar)) {
                    v1 v1Var = (v1) obj;
                    if (v1Var instanceof k) {
                        k((k) obj, th2);
                    } else if (v1Var instanceof s50.t) {
                        m((s50.t) obj, th2);
                    }
                    if (!x()) {
                        o();
                    }
                    p(this.f29844d);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    public final void o() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f29855i;
        p0 p0Var = (p0) atomicReferenceFieldUpdater.get(this);
        if (p0Var == null) {
            return;
        }
        p0Var.dispose();
        atomicReferenceFieldUpdater.set(this, u1.f29880b);
    }

    public final void p(int i11) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i12;
        do {
            atomicIntegerFieldUpdater = f29853g;
            i12 = atomicIntegerFieldUpdater.get(this);
            int i13 = i12 >> 29;
            if (i13 != 0) {
                if (i13 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z5 = i11 == 4;
                t40.c cVar = this.f29856e;
                if (!z5 && (cVar instanceof s50.e)) {
                    boolean z11 = i11 == 1 || i11 == 2;
                    int i14 = this.f29844d;
                    if (z11 == (i14 == 1 || i14 == 2)) {
                        s50.e eVar = (s50.e) cVar;
                        z zVar = eVar.f38948e;
                        t40.i context = eVar.f38949f.getContext();
                        if (zVar.s(context)) {
                            zVar.j(context, this);
                            return;
                        }
                        x0 x0VarA = z1.a();
                        if (x0VarA.f29893d >= 4294967296L) {
                            x0VarA.z(this);
                            return;
                        }
                        x0VarA.D(true);
                        try {
                            e0.w(this, cVar, true);
                            do {
                            } while (x0VarA.C0());
                        } catch (Throwable th2) {
                            try {
                                i(th2);
                            } finally {
                                x0VarA.w(true);
                            }
                        }
                        return;
                    }
                }
                e0.w(this, cVar, z5);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i12, 1073741824 + (536870911 & i12)));
    }

    public Throwable q(q1 q1Var) {
        return q1Var.getCancellationException();
    }

    public final Object r() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        f1 f1Var;
        boolean zX = x();
        do {
            atomicIntegerFieldUpdater = f29853g;
            i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = i11 >> 29;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zX) {
                    B();
                }
                Object obj = f29854h.get(this);
                if (obj instanceof w) {
                    throw ((w) obj).f29888a;
                }
                int i13 = this.f29844d;
                if ((i13 != 1 && i13 != 2) || (f1Var = (f1) this.f29857f.get(a0.f29774c)) == null || f1Var.isActive()) {
                    return g(obj);
                }
                CancellationException cancellationException = f1Var.getCancellationException();
                c(cancellationException);
                throw cancellationException;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, 536870912 + (536870911 & i11)));
        if (((p0) f29855i.get(this)) == null) {
            t();
        }
        if (zX) {
            B();
        }
        return u40.a.f40975b;
    }

    @Override // t40.c
    public final void resumeWith(Object obj) {
        Throwable thA = o40.j.a(obj);
        if (thA != null) {
            obj = new w(thA, false);
        }
        C(obj, this.f29844d, null);
    }

    public final void s() {
        p0 p0VarT = t();
        if (p0VarT == null || (f29854h.get(this) instanceof v1)) {
            return;
        }
        p0VarT.dispose();
        f29855i.set(this, u1.f29880b);
    }

    public final p0 t() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        f1 f1Var = (f1) this.f29857f.get(a0.f29774c);
        if (f1Var == null) {
            return null;
        }
        p0 p0VarQ = e0.q(f1Var, new p(this, 0));
        do {
            atomicReferenceFieldUpdater = f29855i;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, p0VarQ)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return p0VarQ;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z());
        sb2.append(c4.k);
        sb2.append(e0.z(this.f29856e));
        sb2.append("){");
        Object obj = f29854h.get(this);
        if (obj instanceof v1) {
            str = "Active";
        } else {
            str = obj instanceof o ? "Cancelled" : "Completed";
        }
        sb2.append(str);
        sb2.append("}@");
        sb2.append(e0.m(this));
        return sb2.toString();
    }

    public final void v(d50.a aVar) {
        w(new j(aVar, 1));
    }

    public final void w(v1 v1Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f29854h;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, v1Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            if ((obj instanceof k) || (obj instanceof s50.t)) {
                y(v1Var, obj);
                throw null;
            }
            if (obj instanceof w) {
                w wVar = (w) obj;
                if (!w.f29887b.compareAndSet(wVar, 0, 1)) {
                    y(v1Var, obj);
                    throw null;
                }
                if (obj instanceof o) {
                    Throwable th2 = wVar.f29888a;
                    if (v1Var instanceof k) {
                        k((k) v1Var, th2);
                        return;
                    } else {
                        Intrinsics.checkNotNull(v1Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                        m((s50.t) v1Var, th2);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof v)) {
                if (v1Var instanceof s50.t) {
                    return;
                }
                Intrinsics.checkNotNull(v1Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                v vVar = new v(obj, (k) v1Var, (d50.c) null, (Throwable) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, vVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            v vVar2 = (v) obj;
            if (vVar2.f29882b != null) {
                y(v1Var, obj);
                throw null;
            }
            if (v1Var instanceof s50.t) {
                return;
            }
            Intrinsics.checkNotNull(v1Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
            k kVar = (k) v1Var;
            Throwable th3 = vVar2.f29885e;
            if (th3 != null) {
                k(kVar, th3);
                return;
            }
            v vVarA = v.a(vVar2, kVar, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, vVarA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
            return;
        }
    }

    public final boolean x() {
        if (this.f29844d != 2) {
            return false;
        }
        t40.c cVar = this.f29856e;
        Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        s50.e eVar = (s50.e) cVar;
        eVar.getClass();
        return s50.e.f38947i.get(eVar) != null;
    }

    public String z() {
        return "CancellableContinuation";
    }
}
