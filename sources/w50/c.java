package w50;

import g60.v;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import n50.e0;
import s50.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Executor, Closeable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f43965i = AtomicLongFieldUpdater.newUpdater(c.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f43966j = AtomicLongFieldUpdater.newUpdater(c.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater k = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final v f43967l = new v("NOT_IN_STACK", 4);
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f43968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f43969c;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f43970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f43971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f43972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f43973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r f43974h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public c(int i11, int i12, long j11, String str) {
        this.f43968b = i11;
        this.f43969c = i12;
        this.f43970d = j11;
        this.f43971e = str;
        if (i11 < 1) {
            throw new IllegalArgumentException(a2.b.f(i11, "Core pool size ", " should be at least 1").toString());
        }
        if (i12 < i11) {
            throw new IllegalArgumentException(a2.b.e(i12, "Max pool size ", i11, " should be greater than or equals to core pool size ").toString());
        }
        if (i12 > 2097150) {
            throw new IllegalArgumentException(a2.b.f(i12, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j11 <= 0) {
            throw new IllegalArgumentException(a2.b.h(j11, "Idle worker keep alive time ", " must be positive").toString());
        }
        this.f43972f = new f();
        this.f43973g = new f();
        this.f43974h = new r((i11 + 1) * 2);
        this.controlState$volatile = ((long) i11) << 42;
        this._isTerminated$volatile = 0;
    }

    public static /* synthetic */ void u(c cVar, Runnable runnable, int i11) {
        cVar.t(runnable, false, (i11 & 4) == 0);
    }

    public final boolean A() {
        v vVar;
        int iB;
        while (true) {
            long j11 = f43965i.get(this);
            a aVar = (a) this.f43974h.b((int) (2097151 & j11));
            if (aVar == null) {
                aVar = null;
            } else {
                long j12 = (2097152 + j11) & (-2097152);
                Object objC = aVar.c();
                while (true) {
                    vVar = f43967l;
                    if (objC == vVar) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    a aVar2 = (a) objC;
                    iB = aVar2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = aVar2.c();
                }
                if (iB >= 0) {
                    if (f43965i.compareAndSet(this, j11, ((long) iB) | j12)) {
                        aVar.g(vVar);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (aVar == null) {
                return false;
            }
            if (a.f43950j.compareAndSet(aVar, -1, 0)) {
                LockSupport.unpark(aVar);
                return true;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008a  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i11;
        i iVarA;
        if (k.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            a aVar = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
            if (aVar == null || !Intrinsics.areEqual(aVar.f43958i, this)) {
                aVar = null;
            }
            synchronized (this.f43974h) {
                i11 = (int) (f43966j.get(this) & 2097151);
            }
            if (1 <= i11) {
                int i12 = 1;
                while (true) {
                    Object objB = this.f43974h.b(i12);
                    Intrinsics.checkNotNull(objB);
                    a aVar2 = (a) objB;
                    if (aVar2 != aVar) {
                        while (aVar2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(aVar2);
                            aVar2.join(10000L);
                        }
                        m mVar = aVar2.f43951b;
                        f fVar = this.f43973g;
                        mVar.getClass();
                        i iVar = (i) m.f43990b.getAndSet(mVar, null);
                        if (iVar != null) {
                            fVar.a(iVar);
                        }
                        while (true) {
                            i iVarB = mVar.b();
                            if (iVarB == null) {
                                break;
                            } else {
                                fVar.a(iVarB);
                            }
                        }
                    }
                    if (i12 == i11) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
            this.f43973g.b();
            this.f43972f.b();
            while (true) {
                if (aVar != null) {
                    iVarA = aVar.a(true);
                    if (iVarA == null) {
                        iVarA = (i) this.f43972f.d();
                        if (iVarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    iVarA = (i) this.f43972f.d();
                    if (iVarA == null && (iVarA = (i) this.f43973g.d()) == null) {
                        break;
                    }
                }
                try {
                    iVarA.run();
                } catch (Throwable th2) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                }
            }
            if (aVar != null) {
                aVar.h(b.f43963f);
            }
            f43965i.set(this, 0L);
            f43966j.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        u(this, runnable, 6);
    }

    public final int s() {
        synchronized (this.f43974h) {
            try {
                if (k.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f43966j;
                long j11 = atomicLongFieldUpdater.get(this);
                int i11 = (int) (j11 & 2097151);
                int i12 = i11 - ((int) ((j11 & 4398044413952L) >> 21));
                if (i12 < 0) {
                    i12 = 0;
                }
                if (i12 >= this.f43968b) {
                    return 0;
                }
                if (i11 >= this.f43969c) {
                    return 0;
                }
                int i13 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i13 <= 0 || this.f43974h.b(i13) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                a aVar = new a(this, i13);
                this.f43974h.c(i13, aVar);
                if (i13 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i14 = i12 + 1;
                aVar.start();
                return i14;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void t(Runnable runnable, boolean z5, boolean z11) {
        i jVar;
        b bVar;
        k.f43988f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof i) {
            jVar = (i) runnable;
            jVar.f43980b = jNanoTime;
            jVar.f43981c = z5;
        } else {
            jVar = new j(runnable, jNanoTime, z5);
        }
        boolean z12 = jVar.f43981c;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f43966j;
        long jAddAndGet = z12 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        a aVar = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
        if (aVar == null || !Intrinsics.areEqual(aVar.f43958i, this)) {
            aVar = null;
        }
        if (aVar != null && (bVar = aVar.f43953d) != b.f43963f && (jVar.f43981c || bVar != b.f43960c)) {
            aVar.f43957h = true;
            m mVar = aVar.f43951b;
            if (z11) {
                jVar = mVar.a(jVar);
            } else {
                mVar.getClass();
                i iVar = (i) m.f43990b.getAndSet(mVar, jVar);
                jVar = iVar == null ? null : mVar.a(iVar);
            }
        }
        if (jVar != null) {
            if (!(jVar.f43981c ? this.f43973g.a(jVar) : this.f43972f.a(jVar))) {
                throw new RejectedExecutionException(a2.b.k(new StringBuilder(), this.f43971e, " was terminated"));
            }
        }
        boolean z13 = z11 && aVar != null;
        if (z12) {
            if (z13 || A() || z(jAddAndGet)) {
                return;
            }
            A();
            return;
        }
        if (z13 || A() || z(atomicLongFieldUpdater.get(this))) {
            return;
        }
        A();
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        r rVar = this.f43974h;
        int iA = rVar.a();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 1; i16 < iA; i16++) {
            a aVar = (a) rVar.b(i16);
            if (aVar != null) {
                m mVar = aVar.f43951b;
                mVar.getClass();
                int i17 = m.f43990b.get(mVar) != null ? (m.f43991c.get(mVar) - m.f43992d.get(mVar)) + 1 : m.f43991c.get(mVar) - m.f43992d.get(mVar);
                int iOrdinal = aVar.f43953d.ordinal();
                if (iOrdinal == 0) {
                    i11++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i17);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 1) {
                    i12++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(i17);
                    sb3.append('b');
                    arrayList.add(sb3.toString());
                } else if (iOrdinal == 2) {
                    i13++;
                } else if (iOrdinal == 3) {
                    i14++;
                    if (i17 > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(i17);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i15++;
                }
            }
        }
        long j11 = f43966j.get(this);
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.f43971e);
        sb5.append('@');
        sb5.append(e0.m(this));
        sb5.append("[Pool Size {core = ");
        int i18 = this.f43968b;
        sb5.append(i18);
        sb5.append(", max = ");
        sb5.append(this.f43969c);
        sb5.append("}, Worker States {CPU = ");
        sb5.append(i11);
        sb5.append(", blocking = ");
        sb5.append(i12);
        sb5.append(", parked = ");
        sb5.append(i13);
        sb5.append(", dormant = ");
        sb5.append(i14);
        sb5.append(", terminated = ");
        sb5.append(i15);
        sb5.append("}, running workers queues = ");
        sb5.append(arrayList);
        sb5.append(", global CPU queue size = ");
        sb5.append(this.f43972f.c());
        sb5.append(", global blocking queue size = ");
        sb5.append(this.f43973g.c());
        sb5.append(", Control State {created workers= ");
        sb5.append((int) (2097151 & j11));
        sb5.append(", blocking tasks = ");
        sb5.append((int) ((4398044413952L & j11) >> 21));
        sb5.append(", CPUs acquired = ");
        sb5.append(i18 - ((int) ((j11 & 9223367638808264704L) >> 42)));
        sb5.append("}]");
        return sb5.toString();
    }

    public final void w(a aVar, int i11, int i12) {
        while (true) {
            long j11 = f43965i.get(this);
            int i13 = (int) (2097151 & j11);
            long j12 = (2097152 + j11) & (-2097152);
            if (i13 == i11) {
                if (i12 == 0) {
                    Object objC = aVar.c();
                    while (true) {
                        if (objC == f43967l) {
                            i13 = -1;
                            break;
                        }
                        if (objC == null) {
                            i13 = 0;
                            break;
                        }
                        a aVar2 = (a) objC;
                        int iB = aVar2.b();
                        if (iB != 0) {
                            i13 = iB;
                            break;
                        }
                        objC = aVar2.c();
                    }
                } else {
                    i13 = i12;
                }
            }
            if (i13 >= 0) {
                if (f43965i.compareAndSet(this, j11, ((long) i13) | j12)) {
                    return;
                }
            }
        }
    }

    public final boolean z(long j11) {
        int i11 = ((int) (2097151 & j11)) - ((int) ((j11 & 4398044413952L) >> 21));
        if (i11 < 0) {
            i11 = 0;
        }
        int i12 = this.f43968b;
        if (i11 < i12) {
            int iS = s();
            if (iS == 1 && i12 > 1) {
                s();
            }
            if (iS > 0) {
                return true;
            }
        }
        return false;
    }
}
