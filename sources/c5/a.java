package c5;

import la.l6;
import n50.c0;
import na.sc;
import o40.w;
import v40.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends i implements d50.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f4076d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(d dVar, t40.c cVar, int i11) {
        super(2, cVar);
        this.f4074b = i11;
        this.f4076d = dVar;
    }

    @Override // v40.a
    public final t40.c create(Object obj, t40.c cVar) {
        switch (this.f4074b) {
            case 0:
                return new a(this.f4076d, cVar, 0);
            case 1:
                return new a(this.f4076d, cVar, 1);
            case 2:
                return new a(this.f4076d, cVar, 2);
            case 3:
                return new a(this.f4076d, cVar, 3);
            default:
                return new a(this.f4076d, cVar, 4);
        }
    }

    @Override // d50.b
    public final Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) obj;
        t40.c cVar = (t40.c) obj2;
        switch (this.f4074b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((a) create(c0Var, cVar)).invokeSuspend(w.f31517a);
    }

    /* JADX WARN: Unreachable blocks removed: 6, instructions: 6 */
    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f4074b) {
            case 0:
                u40.a aVar = u40.a.f40975b;
                int i11 = this.f4075c;
                if (i11 == 0) {
                    sc.b(obj);
                    l6 l6Var = this.f4076d.f4086a;
                    this.f4075c = 1;
                    if (l6Var.a(null, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sc.b(obj);
                }
                return w.f31517a;
            case 1:
                u40.a aVar2 = u40.a.f40975b;
                int i12 = this.f4075c;
                if (i12 == 0) {
                    sc.b(obj);
                    l6 l6Var2 = this.f4076d.f4086a;
                    this.f4075c = 1;
                    obj = l6Var2.b(this);
                    if (obj == aVar2) {
                        obj = aVar2;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sc.b(obj);
                }
                return obj;
            case 2:
                u40.a aVar3 = u40.a.f40975b;
                int i13 = this.f4075c;
                if (i13 == 0) {
                    sc.b(obj);
                    l6 l6Var3 = this.f4076d.f4086a;
                    this.f4075c = 1;
                    if (l6Var3.d(null, this) == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sc.b(obj);
                }
                return w.f31517a;
            case 3:
                u40.a aVar4 = u40.a.f40975b;
                int i14 = this.f4075c;
                if (i14 == 0) {
                    sc.b(obj);
                    l6 l6Var4 = this.f4076d.f4086a;
                    this.f4075c = 1;
                    if (l6Var4.f(null, this) == aVar4) {
                        return aVar4;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sc.b(obj);
                }
                return w.f31517a;
            default:
                u40.a aVar5 = u40.a.f40975b;
                int i15 = this.f4075c;
                if (i15 == 0) {
                    sc.b(obj);
                    l6 l6Var5 = this.f4076d.f4086a;
                    this.f4075c = 1;
                    if (l6Var5.g(null, this) == aVar5) {
                        return aVar5;
                    }
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sc.b(obj);
                }
                return w.f31517a;
        }
    }
}
