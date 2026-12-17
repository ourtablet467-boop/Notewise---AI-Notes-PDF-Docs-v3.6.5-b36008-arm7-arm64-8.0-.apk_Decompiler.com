package g2;

import kotlin.jvm.internal.Intrinsics;
import n50.a0;
import n50.c0;
import n50.f1;
import t40.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements AutoCloseable, c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f19844b;

    public a(i coroutineContext) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.f19844b = coroutineContext;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        f1 f1Var = (f1) this.f19844b.get(a0.f29774c);
        if (f1Var != null) {
            f1Var.cancel(null);
        }
    }

    @Override // n50.c0
    public final i s() {
        return this.f19844b;
    }
}
