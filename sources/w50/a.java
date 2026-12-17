package w50;

import g60.v;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f43950j = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f43951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ref.ObjectRef f43952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f43953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f43954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f43955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f43956g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f43957h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f43958i;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public a(c cVar, int i11) {
        this.f43958i = cVar;
        setDaemon(true);
        setContextClassLoader(c.class.getClassLoader());
        this.f43951b = new m();
        this.f43952c = new Ref.ObjectRef();
        this.f43953d = b.f43962e;
        this.nextParkedWorker = c.f43967l;
        int iNanoTime = (int) System.nanoTime();
        this.f43956g = iNanoTime == 0 ? 42 : iNanoTime;
        f(i11);
    }

    public final i a(boolean z5) {
        i iVarE;
        i iVarE2;
        long j11;
        b bVar = this.f43953d;
        b bVar2 = b.f43959b;
        c cVar = this.f43958i;
        i iVar = null;
        m mVar = this.f43951b;
        if (bVar != bVar2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.f43966j;
            do {
                j11 = atomicLongFieldUpdater.get(cVar);
                if (((int) ((9223367638808264704L & j11) >> 42)) == 0) {
                    mVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f43990b;
                        i iVar2 = (i) atomicReferenceFieldUpdater.get(mVar);
                        if (iVar2 == null || !iVar2.f43981c) {
                            int i11 = m.f43992d.get(mVar);
                            int i12 = m.f43991c.get(mVar);
                            while (i11 != i12 && m.f43993e.get(mVar) != 0) {
                                i12--;
                                i iVarC = mVar.c(i12, true);
                                if (iVarC != null) {
                                    iVar = iVarC;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(mVar, iVar2, null)) {
                                iVar = iVar2;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(mVar) == iVar2);
                    }
                    if (iVar != null) {
                        return iVar;
                    }
                    i iVar3 = (i) cVar.f43973g.d();
                    return iVar3 == null ? i(1) : iVar3;
                }
            } while (!c.f43966j.compareAndSet(cVar, j11, j11 - 4398046511104L));
            this.f43953d = b.f43959b;
        }
        if (z5) {
            boolean z11 = d(cVar.f43968b * 2) == 0;
            if (z11 && (iVarE2 = e()) != null) {
                return iVarE2;
            }
            mVar.getClass();
            i iVarB = (i) m.f43990b.getAndSet(mVar, null);
            if (iVarB == null) {
                iVarB = mVar.b();
            }
            if (iVarB != null) {
                return iVarB;
            }
            if (!z11 && (iVarE = e()) != null) {
                return iVarE;
            }
        } else {
            i iVarE3 = e();
            if (iVarE3 != null) {
                return iVarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i11) {
        int i12 = this.f43956g;
        int i13 = i12 ^ (i12 << 13);
        int i14 = i13 ^ (i13 >> 17);
        int i15 = i14 ^ (i14 << 5);
        this.f43956g = i15;
        int i16 = i11 - 1;
        return (i16 & i11) == 0 ? i15 & i16 : (i15 & Integer.MAX_VALUE) % i11;
    }

    public final i e() {
        int iD = d(2);
        c cVar = this.f43958i;
        if (iD == 0) {
            i iVar = (i) cVar.f43972f.d();
            return iVar != null ? iVar : (i) cVar.f43973g.d();
        }
        i iVar2 = (i) cVar.f43973g.d();
        return iVar2 != null ? iVar2 : (i) cVar.f43972f.d();
    }

    public final void f(int i11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f43958i.f43971e);
        sb2.append("-worker-");
        sb2.append(i11 == 0 ? "TERMINATED" : String.valueOf(i11));
        setName(sb2.toString());
        this.indexInArray = i11;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(b bVar) {
        b bVar2 = this.f43953d;
        boolean z5 = bVar2 == b.f43959b;
        if (z5) {
            c.f43966j.addAndGet(this.f43958i, 4398046511104L);
        }
        if (bVar2 != bVar) {
            this.f43953d = bVar;
        }
        return z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [T, java.lang.Object, w50.i] */
    /* JADX WARN: Type inference failed for: r7v14, types: [w50.i] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [w50.i] */
    public final i i(int i11) {
        long j11;
        T tC;
        long j12;
        long j13;
        T t10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.f43966j;
        c cVar = this.f43958i;
        int i12 = (int) (atomicLongFieldUpdater.get(cVar) & 2097151);
        Object obj = null;
        if (i12 < 2) {
            return null;
        }
        int iD = d(i12);
        int i13 = 0;
        long jMin = LongCompanionObject.MAX_VALUE;
        while (i13 < i12) {
            iD++;
            if (iD > i12) {
                iD = 1;
            }
            a aVar = (a) cVar.f43974h.b(iD);
            if (aVar != null && aVar != this) {
                m mVar = aVar.f43951b;
                if (i11 != 3) {
                    mVar.getClass();
                    int i14 = m.f43992d.get(mVar);
                    int i15 = m.f43991c.get(mVar);
                    boolean z5 = i11 == 1;
                    while (true) {
                        if (i14 != i15) {
                            j11 = 0;
                            if (!z5 || m.f43993e.get(mVar) != 0) {
                                int i16 = i14 + 1;
                                tC = mVar.c(i14, z5);
                                if (tC != 0) {
                                    break;
                                }
                                i14 = i16;
                            }
                        } else {
                            j11 = 0;
                        }
                        tC = obj;
                        break;
                    }
                } else {
                    tC = mVar.b();
                    j11 = 0;
                }
                Ref.ObjectRef objectRef = this.f43952c;
                if (tC == 0) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f43990b;
                        ?? r14 = (i) atomicReferenceFieldUpdater.get(mVar);
                        if (r14 == 0) {
                            j12 = -1;
                        } else {
                            j12 = -1;
                            if (((r14.f43981c ? 1 : 2) & i11) != 0) {
                                k.f43988f.getClass();
                                m mVar2 = mVar;
                                long jNanoTime = System.nanoTime() - r14.f43980b;
                                long j14 = k.f43984b;
                                if (jNanoTime < j14) {
                                    j13 = j14 - jNanoTime;
                                    t10 = 0;
                                    break;
                                }
                                do {
                                    t10 = 0;
                                    if (atomicReferenceFieldUpdater.compareAndSet(mVar2, r14, null)) {
                                        objectRef.element = r14;
                                        j13 = -1;
                                        break;
                                    }
                                } while (atomicReferenceFieldUpdater.get(mVar2) == r14);
                                mVar = mVar2;
                                obj = null;
                            }
                        }
                        j13 = -2;
                        t10 = obj;
                        break;
                    }
                } else {
                    objectRef.element = tC;
                    t10 = obj;
                    j13 = -1;
                    j12 = -1;
                }
                if (j13 == j12) {
                    i iVar = (i) objectRef.element;
                    objectRef.element = t10;
                    return iVar;
                }
                if (j13 > j11) {
                    jMin = Math.min(jMin, j13);
                }
            }
            i13++;
            obj = null;
        }
        if (jMin == LongCompanionObject.MAX_VALUE) {
            jMin = 0;
        }
        this.f43955f = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long j11;
        loop0: while (true) {
            boolean z5 = false;
            while (true) {
                if (c.k.get(this.f43958i) == 0) {
                    b bVar = this.f43953d;
                    b bVar2 = b.f43963f;
                    if (bVar == bVar2) {
                        break loop0;
                    }
                    i iVarA = a(this.f43957h);
                    if (iVarA != null) {
                        this.f43955f = 0L;
                        c cVar = this.f43958i;
                        this.f43954e = 0L;
                        if (this.f43953d == b.f43961d) {
                            this.f43953d = b.f43960c;
                        }
                        if (!iVarA.f43981c) {
                            try {
                                iVarA.run();
                                break;
                            } catch (Throwable th2) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
                                break;
                            }
                        }
                        if (h(b.f43960c) && !cVar.A() && !cVar.z(c.f43966j.get(cVar))) {
                            cVar.A();
                        }
                        try {
                            iVarA.run();
                        } catch (Throwable th3) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th3);
                        }
                        c.f43966j.addAndGet(cVar, -2097152L);
                        if (this.f43953d == bVar2) {
                            break;
                        }
                        this.f43953d = b.f43962e;
                        break;
                    }
                    this.f43957h = false;
                    if (this.f43955f == 0) {
                        Object obj = this.nextParkedWorker;
                        v vVar = c.f43967l;
                        if (obj != vVar) {
                            f43950j.set(this, -1);
                            while (this.nextParkedWorker != c.f43967l) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f43950j;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                c cVar2 = this.f43958i;
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = c.k;
                                if (atomicIntegerFieldUpdater2.get(cVar2) != 0) {
                                    break;
                                }
                                b bVar3 = this.f43953d;
                                b bVar4 = b.f43963f;
                                if (bVar3 == bVar4) {
                                    break;
                                }
                                h(b.f43961d);
                                Thread.interrupted();
                                if (this.f43954e == 0) {
                                    j11 = 2097151;
                                    this.f43954e = System.nanoTime() + this.f43958i.f43970d;
                                } else {
                                    j11 = 2097151;
                                }
                                LockSupport.parkNanos(this.f43958i.f43970d);
                                if (System.nanoTime() - this.f43954e >= 0) {
                                    this.f43954e = 0L;
                                    c cVar3 = this.f43958i;
                                    synchronized (cVar3.f43974h) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(cVar3) != 0)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = c.f43966j;
                                                if (((int) (atomicLongFieldUpdater.get(cVar3) & j11)) > cVar3.f43968b) {
                                                    if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                        int i11 = this.indexInArray;
                                                        f(0);
                                                        cVar3.w(this, i11, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(cVar3) & j11);
                                                        if (andDecrement != i11) {
                                                            Object objB = cVar3.f43974h.b(andDecrement);
                                                            Intrinsics.checkNotNull(objB);
                                                            a aVar = (a) objB;
                                                            cVar3.f43974h.c(i11, aVar);
                                                            aVar.f(i11);
                                                            cVar3.w(aVar, andDecrement, i11);
                                                        }
                                                        cVar3.f43974h.c(andDecrement, null);
                                                        this.f43953d = bVar4;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            throw th4;
                                        }
                                    }
                                }
                            }
                        } else {
                            c cVar4 = this.f43958i;
                            if (this.nextParkedWorker == vVar) {
                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = c.f43965i;
                                while (true) {
                                    long j12 = atomicLongFieldUpdater2.get(cVar4);
                                    int i12 = this.indexInArray;
                                    this.nextParkedWorker = cVar4.f43974h.b((int) (j12 & 2097151));
                                    c cVar5 = cVar4;
                                    if (c.f43965i.compareAndSet(cVar5, j12, ((j12 + 2097152) & (-2097152)) | ((long) i12))) {
                                        break;
                                    } else {
                                        cVar4 = cVar5;
                                    }
                                }
                            }
                        }
                    } else {
                        if (z5) {
                            h(b.f43961d);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f43955f);
                            this.f43955f = 0L;
                            break;
                        }
                        z5 = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(b.f43963f);
    }
}
