package y50;

import g60.v;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import n2.q;
import n50.h2;
import n50.l;
import n50.m;
import o40.w;
import s50.t;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f45956d = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f45957e = AtomicLongFieldUpdater.newUpdater(g.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f45958f = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f45959g = AtomicLongFieldUpdater.newUpdater(g.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f45960h = AtomicIntegerFieldUpdater.newUpdater(g.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f45961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f45962c;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public g(int i11) {
        this.f45961b = i11;
        if (i11 <= 0) {
            throw new IllegalArgumentException(q.g(i11, "Semaphore should have at least 1 permit, but had ").toString());
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(q.g(i11, "The number of acquired permits should be in 0..").toString());
        }
        j jVar = new j(0L, null, 2);
        this.head$volatile = jVar;
        this.tail$volatile = jVar;
        this._availablePermits$volatile = i11;
        this.f45962c = new m(this, 2);
    }

    public final boolean a(h2 h2Var) {
        Object objA;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45958f;
        j jVar = (j) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f45959g.getAndIncrement(this);
        e eVar = e.f45954b;
        long j11 = andIncrement / ((long) i.f45968f);
        loop0: while (true) {
            objA = s50.a.a(jVar, j11, eVar);
            if (!s50.f.d(objA)) {
                t tVarB = s50.f.b(objA);
                while (true) {
                    t tVar = (t) atomicReferenceFieldUpdater.get(this);
                    if (tVar.f38985c >= tVarB.f38985c) {
                        break loop0;
                    }
                    if (!tVarB.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, tVar, tVarB)) {
                            if (!tVar.f()) {
                                break loop0;
                            }
                            tVar.e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == tVar);
                    if (tVarB.f()) {
                        tVarB.e();
                    }
                }
            } else {
                break;
            }
        }
        j jVar2 = (j) s50.f.b(objA);
        AtomicReferenceArray atomicReferenceArray = jVar2.f45969e;
        int i11 = (int) (andIncrement % ((long) i.f45968f));
        while (!atomicReferenceArray.compareAndSet(i11, null, h2Var)) {
            if (atomicReferenceArray.get(i11) != null) {
                v vVar = i.f45964b;
                v vVar2 = i.f45965c;
                while (!atomicReferenceArray.compareAndSet(i11, vVar, vVar2)) {
                    if (atomicReferenceArray.get(i11) != vVar) {
                        return false;
                    }
                }
                Intrinsics.checkNotNull(h2Var, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
                ((l) h2Var).d(w.f31517a, this.f45962c);
                return true;
            }
        }
        h2Var.b(jVar2, i11);
        return true;
    }

    public final void c() {
        int i11;
        Object objA;
        boolean z5;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f45960h;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i12 = this.f45961b;
            if (andIncrement >= i12) {
                do {
                    i11 = atomicIntegerFieldUpdater.get(this);
                    if (i11 <= i12) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, i12));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i12).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45956d;
            j jVar = (j) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f45957e.getAndIncrement(this);
            long j11 = andIncrement2 / ((long) i.f45968f);
            f fVar = f.f45955b;
            while (true) {
                objA = s50.a.a(jVar, j11, fVar);
                if (!s50.f.d(objA)) {
                    t tVarB = s50.f.b(objA);
                    while (true) {
                        t tVar = (t) atomicReferenceFieldUpdater.get(this);
                        if (tVar.f38985c >= tVarB.f38985c) {
                            break;
                        }
                        if (!tVarB.j()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, tVar, tVarB)) {
                                if (!tVar.f()) {
                                    break;
                                }
                                tVar.e();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == tVar);
                        if (tVarB.f()) {
                            tVarB.e();
                        }
                    }
                } else {
                    break;
                }
            }
            j jVar2 = (j) s50.f.b(objA);
            jVar2.b();
            AtomicReferenceArray atomicReferenceArray = jVar2.f45969e;
            z5 = false;
            if (jVar2.f38985c <= j11) {
                int i13 = (int) (andIncrement2 % ((long) i.f45968f));
                Object andSet = atomicReferenceArray.getAndSet(i13, i.f45964b);
                if (andSet == null) {
                    int i14 = i.f45963a;
                    int i15 = 0;
                    while (true) {
                        if (i15 >= i14) {
                            v vVar = i.f45964b;
                            v vVar2 = i.f45966d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i13, vVar, vVar2)) {
                                    z5 = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i13) == vVar);
                            z5 = !z5;
                            break;
                        }
                        if (atomicReferenceArray.get(i13) == i.f45965c) {
                            z5 = true;
                            break;
                        }
                        i15++;
                    }
                } else if (andSet != i.f45967e) {
                    if (!(andSet instanceof l)) {
                        throw new IllegalStateException(("unexpected: " + andSet).toString());
                    }
                    Intrinsics.checkNotNull(andSet, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
                    l lVar = (l) andSet;
                    v vVarA = lVar.a(w.f31517a, this.f45962c);
                    if (vVarA != null) {
                        lVar.h(vVarA);
                        z5 = true;
                        break;
                        break;
                    }
                }
            }
        } while (!z5);
    }
}
