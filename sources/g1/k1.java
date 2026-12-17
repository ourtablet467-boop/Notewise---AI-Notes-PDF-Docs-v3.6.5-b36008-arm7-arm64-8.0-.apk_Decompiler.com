package g1;

import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k1 extends v40.i implements d50.b {
    @Override // v40.a
    public final t40.c create(Object obj, t40.c cVar) {
        return new k1(2, cVar);
    }

    @Override // d50.b
    public final Object invoke(Object obj, Object obj2) {
        k1 k1Var = (k1) create((q50.i) obj, (t40.c) obj2);
        o40.w wVar = o40.w.f31517a;
        k1Var.invokeSuspend(wVar);
        return wVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        u40.a aVar = u40.a.f40975b;
        sc.b(obj);
        return o40.w.f31517a;
    }
}
