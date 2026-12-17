package j5;

import android.database.SQLException;
import h5.o0;
import h5.p0;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import na.je;
import na.qc;
import na.sc;
import x20.WOEw.iMNzeJvskFp;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements p0, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FunctionReferenceImpl f24794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p5.a f24795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f24796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o0 f24797d;

    /* JADX WARN: Multi-variable type inference failed */
    public s(d50.b bVar, p5.a delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f24794a = (FunctionReferenceImpl) bVar;
        this.f24795b = delegate;
        this.f24796c = new AtomicInteger(0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v3, types: [d50.b, kotlin.jvm.internal.FunctionReferenceImpl] */
    @Override // h5.t
    public final Object a(String str, d50.a aVar, v40.c cVar) throws Exception {
        p pVar;
        if (cVar instanceof p) {
            pVar = (p) cVar;
            int i11 = pVar.f24786f;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                pVar.f24786f = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                pVar = new p(this, cVar);
            }
        } else {
            pVar = new p(this, cVar);
        }
        Object objB = pVar.f24784d;
        Object obj = u40.a.f40975b;
        int i12 = pVar.f24786f;
        if (i12 == 0) {
            sc.b(objB);
            pVar.f24782b = str;
            pVar.f24783c = aVar;
            pVar.f24786f = 1;
            objB = b(pVar);
            if (objB != obj) {
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sc.b(objB);
            return objB;
        }
        aVar = pVar.f24783c;
        str = pVar.f24782b;
        sc.b(objB);
        if (((Boolean) objB).booleanValue()) {
            q qVar = new q(this, str, aVar, null);
            pVar.f24782b = null;
            pVar.f24783c = null;
            pVar.f24786f = 2;
            Object objInvoke = this.f24794a.invoke(qVar, pVar);
            return objInvoke == obj ? obj : objInvoke;
        }
        p5.c cVarP0 = this.f24795b.P0(str);
        try {
            Object objInvoke2 = aVar.invoke(cVarP0);
            i6.w.a(cVarP0, null);
            return objInvoke2;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                i6.w.a(cVarP0, th2);
                throw th3;
            }
        }
    }

    @Override // h5.p0
    public final Boolean b(t40.c cVar) {
        return Boolean.valueOf(this.f24797d != null || this.f24795b.M());
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [d50.b, kotlin.jvm.internal.FunctionReferenceImpl] */
    @Override // h5.p0
    public final Object c(o0 o0Var, d50.b bVar, v40.i iVar) {
        Object objInvoke = this.f24794a.invoke(new r(this, o0Var, bVar, null), iVar);
        u40.a aVar = u40.a.f40975b;
        return objInvoke;
    }

    @Override // j5.g0
    public final p5.a d() {
        return this.f24795b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(o0 o0Var, d50.b bVar, v40.c cVar) {
        o oVar;
        if (cVar instanceof o) {
            oVar = (o) cVar;
            int i11 = oVar.f24781e;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                oVar.f24781e = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                oVar = new o(this, cVar);
            }
        } else {
            oVar = new o(this, cVar);
        }
        Object objInvoke = oVar.f24779c;
        Object obj = u40.a.f40975b;
        int i12 = oVar.f24781e;
        AtomicInteger atomicInteger = this.f24796c;
        int i13 = 1;
        p5.a aVar = this.f24795b;
        try {
            if (i12 == 0) {
                sc.b(objInvoke);
                int iOrdinal = o0Var.ordinal();
                if (iOrdinal == 0) {
                    je.a(aVar, iMNzeJvskFp.hDh);
                } else if (iOrdinal == 1) {
                    je.a(aVar, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    je.a(aVar, "BEGIN EXCLUSIVE TRANSACTION");
                }
                if (atomicInteger.incrementAndGet() > 0) {
                    this.f24797d = o0Var;
                }
                Object nVar = new n(this, 0);
                oVar.f24778b = 1;
                oVar.f24781e = 1;
                objInvoke = bVar.invoke(nVar, oVar);
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i13 = oVar.f24778b;
                sc.b(objInvoke);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                this.f24797d = null;
            }
            if (i13 != 0) {
                je.a(aVar, "END TRANSACTION");
                return objInvoke;
            }
            je.a(aVar, "ROLLBACK TRANSACTION");
            return objInvoke;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                try {
                    if (atomicInteger.decrementAndGet() == 0) {
                        this.f24797d = null;
                    }
                    je.a(aVar, "ROLLBACK TRANSACTION");
                } catch (SQLException e10) {
                    qc.a(th2, e10);
                }
                throw th3;
            }
        }
    }
}
