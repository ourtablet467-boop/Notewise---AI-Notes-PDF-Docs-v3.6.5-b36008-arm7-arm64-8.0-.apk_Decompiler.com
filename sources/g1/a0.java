package g1;

import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends v40.i implements d50.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ boolean f19597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f19598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f19599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f19600g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0(g0 g0Var, int i11, t40.c cVar, int i12) {
        super(2, cVar);
        this.f19595b = i12;
        this.f19598e = g0Var;
        this.f19599f = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // v40.a
    public final t40.c create(Object obj, t40.c cVar) {
        switch (this.f19595b) {
            case 0:
                a0 a0Var = new a0(this.f19598e, this.f19599f, cVar, 0);
                a0Var.f19597d = ((Boolean) obj).booleanValue();
                return a0Var;
            default:
                a0 a0Var2 = new a0(this.f19598e, this.f19599f, cVar, 1);
                a0Var2.f19597d = ((Boolean) obj).booleanValue();
                return a0Var2;
        }
    }

    @Override // d50.b
    public final Object invoke(Object obj, Object obj2) {
        int i11 = this.f19595b;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        t40.c cVar = (t40.c) obj2;
        switch (i11) {
            case 0:
                break;
        }
        return ((a0) create(bool, cVar)).invokeSuspend(o40.w.f31517a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    /* JADX WARN: Code duplicated, block: B:29:0x008a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        Throwable th2;
        int iIntValue;
        ?? r11;
        ?? r12;
        m1 m1Var;
        ?? r13;
        boolean z5;
        Object obj2;
        int iIntValue2;
        int iHashCode;
        switch (this.f19595b) {
            case 0:
                u40.a aVar = u40.a.f40975b;
                ?? r14 = this.f19596c;
                g0 g0Var = this.f19598e;
                try {
                    if (r14 == 0) {
                        sc.b(obj);
                        boolean z11 = this.f19597d;
                        this.f19597d = z11;
                        this.f19596c = 1;
                        obj = g0.g(g0Var, z11, this);
                        if (obj == aVar) {
                            return aVar;
                        }
                        r14 = z11;
                    } else {
                        if (r14 != 1) {
                            if (r14 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            boolean z12 = this.f19597d;
                            th2 = (Throwable) this.f19600g;
                            sc.b(obj);
                            r12 = z12;
                            iIntValue = ((Number) obj).intValue();
                            r11 = r12;
                            b1 b1Var = new b1(th2, iIntValue);
                            r13 = r11;
                            m1Var = b1Var;
                            return new o40.h(m1Var, Boolean.valueOf((boolean) r13));
                        }
                        boolean z13 = this.f19597d;
                        sc.b(obj);
                        r14 = z13;
                    }
                    m1Var = (m1) obj;
                    r13 = r14;
                    break;
                } catch (Throwable th3) {
                    if (r14 != 0) {
                        q0 q0VarH = g0Var.h();
                        this.f19600g = th3;
                        this.f19597d = r14;
                        this.f19596c = 2;
                        Object objE = q0VarH.e(this);
                        if (objE == aVar) {
                            return aVar;
                        }
                        r12 = r14;
                        th2 = th3;
                        obj = objE;
                    } else {
                        ?? r15 = r14;
                        th2 = th3;
                        iIntValue = this.f19599f;
                        r11 = r15 == true ? 1 : 0;
                    }
                    b1 b1Var2 = new b1(th2, iIntValue);
                    r13 = r11;
                    m1Var = b1Var2;
                    return new o40.h(m1Var, Boolean.valueOf((boolean) r13));
                }
                return new o40.h(m1Var, Boolean.valueOf((boolean) r13));
            default:
                u40.a aVar2 = u40.a.f40975b;
                int i11 = this.f19596c;
                g0 g0Var2 = this.f19598e;
                if (i11 != 0) {
                    if (i11 == 1) {
                        z5 = this.f19597d;
                        sc.b(obj);
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        obj2 = this.f19600g;
                        sc.b(obj);
                    }
                    iIntValue2 = ((Number) obj).intValue();
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    return new c(iHashCode, iIntValue2, obj2);
                }
                sc.b(obj);
                z5 = this.f19597d;
                this.f19597d = z5;
                this.f19596c = 1;
                obj = g0Var2.i(this);
                if (obj == aVar2) {
                    return aVar2;
                }
                if (z5) {
                    q0 q0VarH2 = g0Var2.h();
                    this.f19600g = obj;
                    this.f19596c = 2;
                    Object objE2 = q0VarH2.e(this);
                    if (objE2 == aVar2) {
                        return aVar2;
                    }
                    obj2 = obj;
                    obj = objE2;
                    iIntValue2 = ((Number) obj).intValue();
                } else {
                    obj2 = obj;
                    iIntValue2 = this.f19599f;
                }
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                return new c(iHashCode, iIntValue2, obj2);
        }
    }
}
