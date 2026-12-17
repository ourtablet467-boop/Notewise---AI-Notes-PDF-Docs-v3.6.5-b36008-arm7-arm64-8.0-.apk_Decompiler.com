package g1;

import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p extends v40.i implements d50.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f19749c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(int i11, int i12, t40.c cVar) {
        super(i11, cVar);
        this.f19748b = i12;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // v40.a
    public final t40.c create(Object obj, t40.c cVar) {
        switch (this.f19748b) {
            case 0:
                p pVar = new p(2, 0, cVar);
                pVar.f19749c = obj;
                return pVar;
            case 1:
                p pVar2 = new p(2, 1, cVar);
                pVar2.f19749c = obj;
                return pVar2;
            default:
                return new p((ng.h) this.f19749c, cVar);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // d50.b
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f19748b) {
            case 0:
                return ((p) create((m1) obj, (t40.c) obj2)).invokeSuspend(o40.w.f31517a);
            case 1:
                p pVar = (p) create((String) obj, (t40.c) obj2);
                o40.w wVar = o40.w.f31517a;
                pVar.invokeSuspend(wVar);
                return wVar;
            default:
                return ((p) create((ng.h) obj, (t40.c) obj2)).invokeSuspend(o40.w.f31517a);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f19748b) {
            case 0:
                u40.a aVar = u40.a.f40975b;
                sc.b(obj);
                return Boolean.valueOf(!(((m1) this.f19749c) instanceof o0));
            case 1:
                u40.a aVar2 = u40.a.f40975b;
                sc.b(obj);
                return o40.w.f31517a;
            default:
                u40.a aVar3 = u40.a.f40975b;
                sc.b(obj);
                return (ng.h) this.f19749c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(ng.h hVar, t40.c cVar) {
        super(2, cVar);
        this.f19748b = 2;
        this.f19749c = hVar;
    }
}
