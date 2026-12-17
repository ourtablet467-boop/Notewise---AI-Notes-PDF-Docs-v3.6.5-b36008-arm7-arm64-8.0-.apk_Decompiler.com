package h5;

import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends v40.i implements d50.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f21895d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h0(e0 e0Var, t40.c cVar, int i11) {
        super(2, cVar);
        this.f21893b = i11;
        this.f21895d = e0Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // v40.a
    public final t40.c create(Object obj, t40.c cVar) {
        switch (this.f21893b) {
            case 0:
                return new h0(this.f21895d, cVar, 0);
            default:
                return new h0(this.f21895d, cVar, 1);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // d50.b
    public final Object invoke(Object obj, Object obj2) {
        n50.c0 c0Var = (n50.c0) obj;
        t40.c cVar = (t40.c) obj2;
        switch (this.f21893b) {
            case 0:
                break;
        }
        return ((h0) create(c0Var, cVar)).invokeSuspend(o40.w.f31517a);
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f21893b) {
            case 0:
                u40.a aVar = u40.a.f40975b;
                int i11 = this.f21894c;
                if (i11 == 0) {
                    sc.b(obj);
                    this.f21894c = 1;
                    if (e0.m(this.f21895d, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sc.b(obj);
                }
                return o40.w.f31517a;
            default:
                u40.a aVar2 = u40.a.f40975b;
                int i12 = this.f21894c;
                if (i12 == 0) {
                    sc.b(obj);
                    this.f21894c = 1;
                    if (e0.m(this.f21895d, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sc.b(obj);
                }
                return o40.w.f31517a;
        }
    }
}
