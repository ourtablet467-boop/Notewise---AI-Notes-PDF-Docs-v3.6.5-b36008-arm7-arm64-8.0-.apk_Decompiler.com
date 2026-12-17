package u50;

import g1.s;
import java.lang.reflect.InvocationTargetException;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.LongCompanionObject;
import la.q;
import n50.e0;
import na.qc;
import na.sc;
import o40.w;
import q50.h;
import t40.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends n50.a implements y60.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f41000g = AtomicLongFieldUpdater.newUpdater(d.class, "requested$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f41001h = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "producer$volatile");
    private volatile boolean cancellationRequested;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f41002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x30.a f41003f;
    private volatile /* synthetic */ Object producer$volatile;
    private volatile /* synthetic */ long requested$volatile;

    public d(h hVar, x30.a aVar, i iVar) {
        super(iVar, false, true);
        this.f41002e = hVar;
        this.f41003f = aVar;
        this.producer$volatile = new b(this.f29772d, this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public static final Object Z(d dVar, t40.c cVar) throws IllegalAccessException, InvocationTargetException {
        c cVar2;
        dVar.getClass();
        w wVar = w.f31517a;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i11 = cVar2.f40999e;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                cVar2.f40999e = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                cVar2 = new c(dVar, cVar);
            }
        } else {
            cVar2 = new c(dVar, cVar);
        }
        Object obj = cVar2.f40997c;
        u40.a aVar = u40.a.f40975b;
        int i12 = cVar2.f40999e;
        try {
            if (i12 == 0) {
                sc.b(obj);
                cVar2.f40996b = dVar;
                cVar2.f40999e = 1;
                Object objA = dVar.f41002e.a(new s(dVar, 3), cVar2);
                if (objA != aVar) {
                    objA = wVar;
                }
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = cVar2.f40996b;
                sc.b(obj);
            }
            try {
                x30.a aVar2 = dVar.f41003f;
                q30.e eVar = aVar2.f44949b;
                aVar2.f44951d = a40.a.f92b;
                if (!aVar2.f44953f) {
                    aVar2.f44953f = true;
                    Object obj2 = aVar2.f44950c;
                    if (obj2 != null) {
                        eVar.onSuccess(obj2);
                    } else {
                        eVar.onError(new NoSuchElementException());
                    }
                }
            } catch (Throwable th2) {
                e0.p(th2, dVar.f29772d);
            }
        } catch (Throwable th3) {
            if (!dVar.cancellationRequested || dVar.isActive() || th3 != dVar.getCancellationException()) {
                try {
                    x30.a aVar3 = dVar.f41003f;
                    if (aVar3.f44953f) {
                        q.a(th3);
                    } else {
                        aVar3.f44953f = true;
                        aVar3.f44951d = a40.a.f92b;
                        aVar3.f44949b.onError(th3);
                    }
                } catch (Throwable th4) {
                    qc.a(th3, th4);
                    e0.p(th3, dVar.f29772d);
                }
            }
        }
        return wVar;
    }

    @Override // y60.a
    public final void cancel() throws IllegalAccessException, InvocationTargetException {
        this.cancellationRequested = true;
        cancel(null);
    }

    @Override // y60.a
    public final void request(long j11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j12;
        long j13;
        t40.c cVar;
        if (j11 <= 0) {
            return;
        }
        do {
            atomicLongFieldUpdater = f41000g;
            j12 = atomicLongFieldUpdater.get(this);
            j13 = j12 + j11;
            if (j13 <= 0) {
                j13 = LongCompanionObject.MAX_VALUE;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j12, j13));
        if (j12 <= 0) {
            do {
                cVar = (t40.c) f41001h.getAndSet(this, null);
            } while (cVar == null);
            cVar.resumeWith(w.f31517a);
        }
    }
}
