package td;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f40239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f40240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f40241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f40242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f40243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f40244g;

    public /* synthetic */ c(e eVar, Runnable runnable, long j11, long j12, TimeUnit timeUnit, int i11) {
        this.f40239b = i11;
        this.f40240c = eVar;
        this.f40241d = runnable;
        this.f40242e = j11;
        this.f40243f = j12;
        this.f40244g = timeUnit;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // td.f
    public final ScheduledFuture a(rt.a aVar) {
        switch (this.f40239b) {
            case 0:
                e eVar = this.f40240c;
                return eVar.f40250c.scheduleAtFixedRate(new d(eVar, this.f40241d, aVar, 0), this.f40242e, this.f40243f, this.f40244g);
            default:
                e eVar2 = this.f40240c;
                return eVar2.f40250c.scheduleWithFixedDelay(new d(eVar2, this.f40241d, aVar, 2), this.f40242e, this.f40243f, this.f40244g);
        }
    }
}
