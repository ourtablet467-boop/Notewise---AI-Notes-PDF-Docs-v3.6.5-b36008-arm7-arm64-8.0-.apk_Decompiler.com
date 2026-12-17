package g1;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s implements q50.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19764c;

    public /* synthetic */ s(Object obj, int i11) {
        this.f19763b = i11;
        this.f19764c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x011c  */
    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    @Override // q50.i
    public final Object c(Object obj, t40.c frame) throws Throwable {
        r rVar;
        Object objF;
        switch (this.f19763b) {
            case 0:
                if (frame instanceof r) {
                    rVar = (r) frame;
                    int i11 = rVar.f19757c;
                    if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                        rVar.f19757c = i11 - IntCompanionObject.MIN_VALUE;
                    } else {
                        rVar = new r(this, frame);
                    }
                } else {
                    rVar = new r(this, frame);
                }
                Object obj2 = rVar.f19756b;
                u40.a aVar = u40.a.f40975b;
                int i12 = rVar.f19757c;
                if (i12 == 0) {
                    sc.b(obj2);
                    q50.i iVar = (q50.i) this.f19764c;
                    m1 m1Var = (m1) obj;
                    if (m1Var instanceof b1) {
                        throw ((b1) m1Var).f19609b;
                    }
                    if (!(m1Var instanceof c)) {
                        if ((m1Var instanceof o0) || (m1Var instanceof n1) || (m1Var instanceof a1)) {
                            throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    Object obj3 = ((c) m1Var).f19610b;
                    rVar.f19757c = 1;
                    if (iVar.c(obj3, rVar) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sc.b(obj2);
                }
                return o40.w.f31517a;
            case 1:
                g0 g0Var = (g0) this.f19764c;
                return ((g0Var.f19663h.D() instanceof o0) || (objF = g0.f(g0Var, true, frame)) != u40.a.f40975b) ? o40.w.f31517a : objF;
            case 2:
                kg.k0 k0Var = (kg.k0) obj;
                kg.g1 g1Var = (kg.g1) this.f19764c;
                Intrinsics.checkNotNullParameter(k0Var, "<set-?>");
                g1Var.f26351h = k0Var;
                if (g1Var.f26353j) {
                    g1Var.f26353j = false;
                    g1Var.c();
                }
                Object objA = kg.g1.a(g1Var, k0Var.f26395a.f26417a, kg.d1.f26308b, frame);
                return objA == u40.a.f40975b ? objA : o40.w.f31517a;
            default:
                u50.d dVar = (u50.d) this.f19764c;
                x30.a aVar2 = dVar.f41003f;
                if (!aVar2.f44953f) {
                    long j11 = aVar2.f44952e;
                    if (j11 == 0) {
                        aVar2.f44953f = true;
                        aVar2.f44951d.cancel();
                        aVar2.f44951d = a40.a.f92b;
                        aVar2.f44949b.onSuccess(obj);
                    } else {
                        aVar2.f44952e = j11 + 1;
                    }
                }
                long jDecrementAndGet = u50.d.f41000g.decrementAndGet(dVar);
                o40.w wVar = o40.w.f31517a;
                if (jDecrementAndGet <= 0) {
                    n50.n nVar = new n50.n(1, oa.w0.b(frame));
                    nVar.s();
                    u50.d.f41001h.set(dVar, nVar);
                    Object objR = nVar.r();
                    u40.a aVar3 = u40.a.f40975b;
                    if (objR == aVar3) {
                        Intrinsics.checkNotNullParameter(frame, "frame");
                    }
                    if (objR == aVar3) {
                        return objR;
                    }
                } else {
                    n50.e0.j(dVar.f29772d);
                }
                return wVar;
        }
    }
}
