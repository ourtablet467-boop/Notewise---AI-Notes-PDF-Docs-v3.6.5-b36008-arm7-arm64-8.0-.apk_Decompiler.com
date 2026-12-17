package g1;

import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u0 extends v40.i implements d50.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x0 f19778c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u0(x0 x0Var, t40.c cVar, int i11) {
        super(2, cVar);
        this.f19777b = i11;
        this.f19778c = x0Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // v40.a
    public final t40.c create(Object obj, t40.c cVar) {
        switch (this.f19777b) {
            case 0:
                return new u0(this.f19778c, cVar, 0);
            default:
                return new u0(this.f19778c, cVar, 1);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // d50.b
    public final Object invoke(Object obj, Object obj2) {
        n50.c0 c0Var = (n50.c0) obj;
        t40.c cVar = (t40.c) obj2;
        switch (this.f19777b) {
            case 0:
                break;
        }
        return ((u0) create(c0Var, cVar)).invokeSuspend(o40.w.f31517a);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f19777b;
        x0 x0Var = this.f19778c;
        switch (i11) {
            case 0:
                u40.a aVar = u40.a.f40975b;
                sc.b(obj);
                f1 f1Var = (f1) ((g1) x0Var.f19812i.getValue());
                return new Integer(f1Var.f19654b.nativeGetCounterValue(f1Var.f19655c));
            default:
                u40.a aVar2 = u40.a.f40975b;
                sc.b(obj);
                f1 f1Var2 = (f1) ((g1) x0Var.f19812i.getValue());
                return new Integer(f1Var2.f19654b.nativeIncrementAndGetCounterValue(f1Var2.f19655c));
        }
    }
}
