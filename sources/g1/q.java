package g1;

import com.onesignal.common.IVU.hoJsJDhUUYm;
import java.io.IOException;
import la.p8;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends v40.i implements d50.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19751b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f19753d;

    public /* synthetic */ q(int i11, t40.c cVar) {
        super(i11, cVar);
    }

    @Override // d50.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f19751b) {
            case 0:
                return new q((g0) this.f19753d, (t40.c) obj3).invokeSuspend(o40.w.f31517a);
            default:
                ((Boolean) obj2).getClass();
                q qVar = new q(3, (t40.c) obj3);
                qVar.f19753d = (h0) obj;
                return qVar.invokeSuspend(o40.w.f31517a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(g0 g0Var, t40.c cVar) {
        super(3, cVar);
        this.f19753d = g0Var;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) throws IOException {
        switch (this.f19751b) {
            case 0:
                u40.a aVar = u40.a.f40975b;
                int i11 = this.f19752c;
                if (i11 == 0) {
                    sc.b(obj);
                    g0 g0Var = (g0) this.f19753d;
                    this.f19752c = 1;
                    if (g0.b(g0Var, this) == aVar) {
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
                int i12 = this.f19752c;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sc.b(obj);
                    return obj;
                }
                sc.b(obj);
                h0 h0Var = (h0) this.f19753d;
                this.f19752c = 1;
                if (h0Var.f19670c.get()) {
                    throw new IllegalStateException(hoJsJDhUUYm.buu);
                }
                Object objA = p8.a(h0Var.f19668a, new z(h0Var, (t40.c) null, 1), this);
                return objA == aVar2 ? aVar2 : objA;
        }
    }
}
