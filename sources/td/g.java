package td;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends y.g implements ScheduledFuture {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ScheduledFuture f40251i;

    public g(f fVar) {
        this.f40251i = fVar.a(new rt.a(this, 9));
    }

    @Override // y.g
    public final void b() {
        ScheduledFuture scheduledFuture = this.f40251i;
        Object obj = this.f45768b;
        scheduledFuture.cancel((obj instanceof y.a) && ((y.a) obj).f45749a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f40251i.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f40251i.getDelay(timeUnit);
    }
}
