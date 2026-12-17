package n50;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c[] f29791a;

    public d(c[] cVarArr) {
        this.f29791a = cVarArr;
    }

    @Override // n50.k
    public final void a(Throwable th2) {
        b();
    }

    public final void b() {
        for (c cVar : this.f29791a) {
            p0 p0Var = cVar.f29786g;
            if (p0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handle");
                p0Var = null;
            }
            p0Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.f29791a + ']';
    }
}
