package g60;

import com.google.firebase.storage.d0;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class s extends v40.h implements d50.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ o40.b f20339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a8.a f20340e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(a8.a aVar, t40.c cVar) {
        super(3, cVar);
        this.f20340e = aVar;
    }

    @Override // d50.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        s sVar = new s(this.f20340e, (t40.c) obj3);
        sVar.f20339d = (o40.b) obj;
        return sVar.invokeSuspend(o40.w.f31517a);
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        a8.a aVar = this.f20340e;
        d0 d0Var = (d0) aVar.f195d;
        u40.a aVar2 = u40.a.f40975b;
        int i11 = this.f20338c;
        if (i11 == 0) {
            sc.b(obj);
            o40.b bVar = this.f20339d;
            byte bF = d0Var.F();
            if (bF == 1) {
                return aVar.q(true);
            }
            if (bF == 0) {
                return aVar.q(false);
            }
            if (bF != 6) {
                if (bF == 8) {
                    return aVar.o();
                }
                d0.t(d0Var, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.f20338c = 1;
            obj = a8.a.e(aVar, bVar, this);
            if (obj == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sc.b(obj);
        }
        return (f60.m) obj;
    }
}
