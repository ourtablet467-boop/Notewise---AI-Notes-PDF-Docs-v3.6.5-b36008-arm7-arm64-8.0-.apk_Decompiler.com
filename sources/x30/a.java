package x30;

import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import la.q;
import q30.e;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements r30.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f44949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f44950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y60.a f44951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f44952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f44953f;

    public a(e eVar, Object obj) {
        this.f44949b = eVar;
        this.f44950c = obj;
    }

    public final void a(y60.a aVar) {
        if (this.f44951d != null) {
            aVar.cancel();
            q.a(new ProtocolViolationException("Subscription already set!"));
        } else {
            this.f44951d = aVar;
            this.f44949b.a(this);
            aVar.request(1L);
        }
    }

    @Override // r30.b
    public final void dispose() {
        this.f44951d.cancel();
        this.f44951d = a40.a.f92b;
    }
}
