package ng;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
import kg.l1;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import n50.e0;
import na.sc;
import o40.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f30758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g1.h f30759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f30760c;

    public o(t40.i backgroundDispatcher, l1 timeProvider, g1.h sessionConfigsDataStore) {
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(sessionConfigsDataStore, "sessionConfigsDataStore");
        this.f30758a = timeProvider;
        this.f30759b = sessionConfigsDataStore;
        this.f30760c = new AtomicReference();
        e0.u(e0.b(backgroundDispatcher), null, null, new m(this, null, 0), 3);
    }

    public final h a() throws Throwable {
        AtomicReference atomicReference = this.f30760c;
        if (atomicReference.get() != null) {
            break;
            break;
        }
        Object objX = e0.x(t40.j.f39952b, new m(this, null, 1));
        while (!atomicReference.compareAndSet(null, objX)) {
            if (atomicReference.get() != null) {
                break;
            }
        }
        Object obj = atomicReference.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (h) obj;
    }

    public final boolean b() {
        Long l11 = a().f30743e;
        Integer num = a().f30742d;
        return l11 == null || num == null || this.f30758a.a().f26400c - l11.longValue() >= ((long) num.intValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Object c(h hVar, v40.c cVar) {
        n nVar;
        if (cVar instanceof n) {
            nVar = (n) cVar;
            int i11 = nVar.f30757d;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                nVar.f30757d = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                nVar = new n(this, cVar);
            }
        } else {
            nVar = new n(this, cVar);
        }
        Object obj = nVar.f30755b;
        u40.a aVar = u40.a.f40975b;
        int i12 = nVar.f30757d;
        try {
            if (i12 == 0) {
                sc.b(obj);
                g1.h hVar2 = this.f30759b;
                g1.p pVar = new g1.p(hVar, null);
                nVar.f30757d = 1;
                if (hVar2.a(pVar, nVar) == aVar) {
                    return aVar;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sc.b(obj);
            }
        } catch (IOException e10) {
            e10.toString();
        }
        return w.f31517a;
    }
}
