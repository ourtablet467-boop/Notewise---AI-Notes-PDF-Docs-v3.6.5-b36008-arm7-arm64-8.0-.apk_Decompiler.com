package ng;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import o40.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements q50.i, FunctionAdapter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f30751b;

    public l(AtomicReference atomicReference) {
        this.f30751b = atomicReference;
    }

    @Override // q50.i
    public final Object c(Object obj, t40.c cVar) {
        this.f30751b.set((h) obj);
        u40.a aVar = u40.a.f40975b;
        return w.f31517a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof q50.i) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final o40.c getFunctionDelegate() {
        return new AdaptedFunctionReference(2, this.f30751b, AtomicReference.class, "set", "set(Ljava/lang/Object;)V", 4);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
