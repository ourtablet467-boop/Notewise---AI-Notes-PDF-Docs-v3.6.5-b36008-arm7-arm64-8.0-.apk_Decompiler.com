package h00;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class r4 extends w4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicIntegerFieldUpdater f21396c;

    public r4(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.f21396c = atomicIntegerFieldUpdater;
    }

    @Override // h00.w4
    public final boolean r(t4 t4Var) {
        return this.f21396c.compareAndSet(t4Var, 0, -1);
    }

    @Override // h00.w4
    public final void s(t4 t4Var) {
        this.f21396c.set(t4Var, 0);
    }
}
