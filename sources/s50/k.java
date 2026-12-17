package s50;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import n50.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f38966b = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f38967c = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f38968d = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    public final boolean c(k kVar, int i11) {
        while (true) {
            k kVarD = d();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f38967c;
            if (kVarD == null) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                while (true) {
                    kVarD = (k) obj;
                    if (!kVarD.g()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(kVarD);
                }
            }
            if (kVarD instanceof h) {
                return (((h) kVarD).f38965e & i11) == 0 && kVarD.c(kVar, i11);
            }
            atomicReferenceFieldUpdater.set(kVar, kVarD);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f38966b;
            atomicReferenceFieldUpdater2.set(kVar, this);
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(kVarD, this, kVar)) {
                    kVar.e(this);
                    return true;
                }
            } while (atomicReferenceFieldUpdater2.get(kVarD) == this);
        }
    }

    public final k d() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f38967c;
            k kVar = (k) atomicReferenceFieldUpdater2.get(this);
            k kVar2 = kVar;
            while (true) {
                k kVar3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = f38966b;
                    obj = atomicReferenceFieldUpdater.get(kVar2);
                    if (obj == this) {
                        if (kVar == kVar2) {
                            return kVar2;
                        }
                        while (!atomicReferenceFieldUpdater2.compareAndSet(this, kVar, kVar2)) {
                            if (atomicReferenceFieldUpdater2.get(this) != kVar) {
                                break;
                            }
                        }
                        return kVar2;
                    }
                    if (g()) {
                        return null;
                    }
                    if (!(obj instanceof q)) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        kVar3 = kVar2;
                        kVar2 = (k) obj;
                    } else {
                        if (kVar3 != null) {
                            break;
                        }
                        kVar2 = (k) atomicReferenceFieldUpdater2.get(kVar2);
                    }
                }
                k kVar4 = ((q) obj).f38982a;
                while (!atomicReferenceFieldUpdater.compareAndSet(kVar3, kVar2, kVar4)) {
                    if (atomicReferenceFieldUpdater.get(kVar3) != kVar2) {
                        break;
                    }
                }
                kVar2 = kVar3;
            }
        }
    }

    public final void e(k kVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f38967c;
            k kVar2 = (k) atomicReferenceFieldUpdater.get(kVar);
            if (f38966b.get(this) != kVar) {
                return;
            }
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(kVar, kVar2, this)) {
                    if (g()) {
                        kVar.d();
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(kVar) == kVar2);
        }
    }

    public final k f() {
        k kVar;
        Object obj = f38966b.get(this);
        q qVar = obj instanceof q ? (q) obj : null;
        if (qVar != null && (kVar = qVar.f38982a) != null) {
            return kVar;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (k) obj;
    }

    public boolean g() {
        return f38966b.get(this) instanceof q;
    }

    public String toString() {
        return new j(this, e0.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + e0.m(this);
    }
}
