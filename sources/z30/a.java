package z30;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends q30.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r30.a f47349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r30.a f47350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f47351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f47352e;

    public a(c cVar) {
        this.f47351d = cVar;
        r30.a aVar = new r30.a(1);
        r30.a aVar2 = new r30.a(0);
        this.f47349b = aVar2;
        r30.a aVar3 = new r30.a(1);
        this.f47350c = aVar3;
        aVar3.a(aVar);
        aVar3.a(aVar2);
    }

    @Override // q30.c
    public final r30.b a(q30.b bVar, long j11, TimeUnit timeUnit) {
        return this.f47352e ? u30.c.f40822b : this.f47351d.b(bVar, j11, timeUnit, this.f47349b);
    }

    @Override // r30.b
    public final void dispose() {
        if (this.f47352e) {
            return;
        }
        this.f47352e = true;
        this.f47350c.dispose();
    }
}
