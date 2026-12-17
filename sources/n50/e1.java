package n50;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e1 extends h1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f29810g = AtomicIntegerFieldUpdater.newUpdater(e1.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d50.a f29811f;

    public e1(d50.a aVar) {
        this.f29811f = aVar;
    }

    @Override // n50.h1
    public final boolean i() {
        return true;
    }

    @Override // n50.h1
    public final void j(Throwable th2) {
        if (f29810g.compareAndSet(this, 0, 1)) {
            this.f29811f.invoke(th2);
        }
    }
}
