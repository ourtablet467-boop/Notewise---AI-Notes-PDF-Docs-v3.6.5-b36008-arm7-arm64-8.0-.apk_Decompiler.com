package n50;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 implements p0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledFuture f29862b;

    public o0(ScheduledFuture scheduledFuture) {
        this.f29862b = scheduledFuture;
    }

    @Override // n50.p0
    public final void dispose() {
        this.f29862b.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f29862b + ']';
    }
}
