package n50;

import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Thread f29827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x0 f29828f;

    public h(t40.i iVar, Thread thread, x0 x0Var) {
        super(iVar, true, true);
        this.f29827e = thread;
        this.f29828f = x0Var;
    }

    @Override // n50.q1
    public final void i(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f29827e;
        if (Intrinsics.areEqual(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
