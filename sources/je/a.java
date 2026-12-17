package je;

import j5.n;
import kotlin.jvm.internal.Intrinsics;
import na.sc;
import o40.w;
import v40.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends i implements d50.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f25099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d50.a f25100d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d50.a aVar, t40.c cVar) {
        super(2, cVar);
        this.f25098b = 0;
        this.f25100d = aVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // v40.a
    public final t40.c create(Object obj, t40.c cVar) {
        switch (this.f25098b) {
            case 0:
                a aVar = new a(this.f25100d, cVar);
                aVar.f25099c = obj;
                return aVar;
            case 1:
                a aVar2 = new a(cVar, this.f25100d, 1);
                aVar2.f25099c = obj;
                return aVar2;
            default:
                a aVar3 = new a(cVar, this.f25100d, 2);
                aVar3.f25099c = obj;
                return aVar3;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // d50.b
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f25098b) {
            case 0:
                a aVar = (a) create((k1.a) obj, (t40.c) obj2);
                w wVar = w.f31517a;
                aVar.invokeSuspend(wVar);
                return wVar;
            case 1:
                return ((a) create((n) obj, (t40.c) obj2)).invokeSuspend(w.f31517a);
            default:
                return ((a) create((n) obj, (t40.c) obj2)).invokeSuspend(w.f31517a);
        }
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f25098b;
        d50.a aVar = this.f25100d;
        switch (i11) {
            case 0:
                u40.a aVar2 = u40.a.f40975b;
                sc.b(obj);
                aVar.invoke((k1.a) this.f25099c);
                return w.f31517a;
            case 1:
                u40.a aVar3 = u40.a.f40975b;
                sc.b(obj);
                n nVar = (n) this.f25099c;
                Intrinsics.checkNotNull(nVar, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return aVar.invoke(nVar.d());
            default:
                u40.a aVar4 = u40.a.f40975b;
                sc.b(obj);
                n nVar2 = (n) this.f25099c;
                Intrinsics.checkNotNull(nVar2, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return aVar.invoke(nVar2.d());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(t40.c cVar, d50.a aVar, int i11) {
        super(2, cVar);
        this.f25098b = i11;
        this.f25100d = aVar;
    }
}
