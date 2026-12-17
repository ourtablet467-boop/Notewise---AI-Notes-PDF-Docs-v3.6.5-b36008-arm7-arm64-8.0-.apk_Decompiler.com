package je;

import k1.d;
import na.sc;
import o40.w;
import v40.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends i implements d50.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f25101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f25102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Long f25103d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, Long l11, t40.c cVar) {
        super(2, cVar);
        this.f25102c = dVar;
        this.f25103d = l11;
    }

    @Override // v40.a
    public final t40.c create(Object obj, t40.c cVar) {
        b bVar = new b(this.f25102c, this.f25103d, cVar);
        bVar.f25101b = obj;
        return bVar;
    }

    @Override // d50.b
    public final Object invoke(Object obj, Object obj2) {
        b bVar = (b) create((k1.a) obj, (t40.c) obj2);
        w wVar = w.f31517a;
        bVar.invokeSuspend(wVar);
        return wVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        u40.a aVar = u40.a.f40975b;
        sc.b(obj);
        ((k1.a) this.f25101b).d(this.f25102c, this.f25103d);
        return w.f31517a;
    }
}
