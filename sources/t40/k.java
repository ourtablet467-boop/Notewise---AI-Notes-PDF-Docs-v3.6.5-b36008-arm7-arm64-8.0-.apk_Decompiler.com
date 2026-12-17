package t40;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import lr.JO.FNWFiOIt;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements c, v40.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f39953c = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "result");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f39954b;
    private volatile Object result;

    public k(c delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        u40.a aVar = u40.a.f40976c;
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f39954b = delegate;
        this.result = aVar;
    }

    public final Object b() {
        Object obj = this.result;
        u40.a aVar = u40.a.f40976c;
        if (obj == aVar) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f39953c;
            u40.a aVar2 = u40.a.f40975b;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, aVar2)) {
                if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    obj = this.result;
                }
            }
            return u40.a.f40975b;
        }
        if (obj == u40.a.f40977d) {
            return u40.a.f40975b;
        }
        if (obj instanceof o40.i) {
            throw ((o40.i) obj).f31493b;
        }
        return obj;
    }

    @Override // v40.d
    public final v40.d getCallerFrame() {
        c cVar = this.f39954b;
        if (cVar instanceof v40.d) {
            return (v40.d) cVar;
        }
        return null;
    }

    @Override // t40.c
    public final i getContext() {
        return this.f39954b.getContext();
    }

    public final String toString() {
        return "SafeContinuation for " + this.f39954b;
    }

    @Override // t40.c
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            u40.a aVar = u40.a.f40976c;
            if (obj2 == aVar) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f39953c;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    }
                }
                return;
            }
            u40.a aVar2 = u40.a.f40975b;
            if (obj2 != aVar2) {
                throw new IllegalStateException(FNWFiOIt.SGdCplJfUz);
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f39953c;
            u40.a aVar3 = u40.a.f40977d;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, aVar2, aVar3)) {
                    this.f39954b.resumeWith(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater2.get(this) == aVar2);
        }
    }
}
