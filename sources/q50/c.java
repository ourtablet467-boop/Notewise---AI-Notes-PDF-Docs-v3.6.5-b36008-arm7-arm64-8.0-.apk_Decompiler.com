package q50;

import kotlin.jvm.internal.IntCompanionObject;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v40.i f36515f;

    /* JADX WARN: Multi-variable type inference failed */
    public c(d50.b bVar, t40.i iVar, int i11, p50.a aVar) {
        super(bVar, iVar, i11, aVar);
        this.f36515f = (v40.i) bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // q50.d, r50.d
    public final Object c(p50.q qVar, t40.c cVar) {
        b bVar;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i11 = bVar.f36510e;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                bVar.f36510e = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                bVar = new b(this, (v40.c) cVar);
            }
        } else {
            bVar = new b(this, (v40.c) cVar);
        }
        Object obj = bVar.f36508c;
        Object obj2 = u40.a.f40975b;
        int i12 = bVar.f36510e;
        if (i12 == 0) {
            sc.b(obj);
            bVar.f36507b = qVar;
            bVar.f36510e = 1;
            if (super.c(qVar, bVar) == obj2) {
                return obj2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qVar = bVar.f36507b;
            sc.b(obj);
        }
        if (((p50.p) qVar).f34335e.w()) {
            return o40.w.f31517a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [d50.b, v40.i] */
    @Override // q50.d, r50.d
    public final r50.d d(t40.i iVar, int i11, p50.a aVar) {
        return new c(this.f36515f, iVar, i11, aVar);
    }
}
