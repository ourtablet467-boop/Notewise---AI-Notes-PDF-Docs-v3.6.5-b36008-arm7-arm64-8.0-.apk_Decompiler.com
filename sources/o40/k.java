package o40;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements e, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f31495d = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "c");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Function0 f31496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Object f31497c;

    @Override // o40.e
    public final Object getValue() {
        Object obj = this.f31497c;
        t tVar = t.f31513a;
        if (obj != tVar) {
            return obj;
        }
        Function0 function0 = this.f31496b;
        if (function0 != null) {
            Object objInvoke = function0.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31495d;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, tVar, objInvoke)) {
                if (atomicReferenceFieldUpdater.get(this) != tVar) {
                }
            }
            this.f31496b = null;
            return objInvoke;
        }
        return this.f31497c;
    }

    public final String toString() {
        return this.f31497c != t.f31513a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
