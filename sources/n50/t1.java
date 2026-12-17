package n50;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class t1 extends t40.a implements f1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t1 f29877c = new t1(a0.f29774c);

    @Override // n50.f1
    public final q attachChild(s sVar) {
        return u1.f29880b;
    }

    @Override // n50.f1
    public final CancellationException getCancellationException() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // n50.f1
    public final j50.i getChildren() {
        return j50.e.f24835a;
    }

    @Override // n50.f1
    public final p0 invokeOnCompletion(d50.a aVar) {
        return u1.f29880b;
    }

    @Override // n50.f1
    public final boolean isActive() {
        return true;
    }

    @Override // n50.f1
    public final boolean isCancelled() {
        return false;
    }

    @Override // n50.f1
    public final Object join(t40.c cVar) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // n50.f1
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // n50.f1
    public final p0 invokeOnCompletion(boolean z5, boolean z11, d50.a aVar) {
        return u1.f29880b;
    }

    @Override // n50.f1
    public final void cancel(CancellationException cancellationException) {
    }
}
