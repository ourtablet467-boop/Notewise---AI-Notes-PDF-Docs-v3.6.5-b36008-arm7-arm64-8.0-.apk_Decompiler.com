package q50;

import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.IntCompanionObject;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class m implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g1.t f36570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g1.q f36571c;

    public m(g1.t tVar, g1.q qVar) {
        this.f36570b = tVar;
        this.f36571c = qVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // q50.h
    public final Object a(i iVar, t40.c cVar) {
        l lVar;
        m mVar;
        p0 p0Var;
        g1.q qVar;
        r50.t tVar;
        Throwable th2;
        r50.t tVar2;
        Object objInvoke;
        if (cVar instanceof l) {
            lVar = (l) cVar;
            int i11 = lVar.f36566c;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                lVar.f36566c = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                lVar = new l(this, cVar);
            }
        } else {
            lVar = new l(this, cVar);
        }
        Object obj = lVar.f36565b;
        u40.a aVar = u40.a.f40975b;
        int i12 = lVar.f36566c;
        if (i12 == 0) {
            sc.b(obj);
            try {
                g1.t tVar3 = this.f36570b;
                lVar.f36568e = this;
                lVar.f36569f = iVar;
                lVar.f36566c = 1;
                if (tVar3.a(iVar, lVar) != aVar) {
                    mVar = this;
                    tVar = new r50.t(iVar, lVar.getContext());
                    g1.q qVar2 = mVar.f36571c;
                    lVar.f36568e = tVar;
                    lVar.f36569f = null;
                    lVar.f36566c = 3;
                    InlineMarker.mark(6);
                    objInvoke = qVar2.invoke(tVar, null, lVar);
                    InlineMarker.mark(7);
                    if (objInvoke != aVar) {
                        tVar2 = tVar;
                        tVar2.releaseIntercepted();
                        return o40.w.f31517a;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                mVar = this;
                p0Var = new p0(th);
                qVar = mVar.f36571c;
                lVar.f36568e = th;
                lVar.f36569f = null;
                lVar.f36566c = 2;
                if (p.a(p0Var, qVar, th, lVar) == aVar) {
                    throw th;
                }
            }
            return aVar;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                Throwable th4 = (Throwable) lVar.f36568e;
                sc.b(obj);
                throw th4;
            }
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tVar2 = (r50.t) lVar.f36568e;
            try {
                sc.b(obj);
                tVar2.releaseIntercepted();
                return o40.w.f31517a;
            } catch (Throwable th5) {
                th2 = th5;
                tVar2.releaseIntercepted();
                throw th2;
            }
        }
        iVar = lVar.f36569f;
        mVar = (m) lVar.f36568e;
        try {
            sc.b(obj);
            tVar = new r50.t(iVar, lVar.getContext());
            try {
                g1.q qVar3 = mVar.f36571c;
                lVar.f36568e = tVar;
                lVar.f36569f = null;
                lVar.f36566c = 3;
                InlineMarker.mark(6);
                objInvoke = qVar3.invoke(tVar, null, lVar);
                InlineMarker.mark(7);
                if (objInvoke != aVar) {
                    tVar2 = tVar;
                    tVar2.releaseIntercepted();
                    return o40.w.f31517a;
                }
            } catch (Throwable th6) {
                th2 = th6;
                tVar2 = tVar;
                tVar2.releaseIntercepted();
                throw th2;
            }
        } catch (Throwable th7) {
            th = th7;
            p0Var = new p0(th);
            qVar = mVar.f36571c;
            lVar.f36568e = th;
            lVar.f36569f = null;
            lVar.f36566c = 2;
            if (p.a(p0Var, qVar, th, lVar) == aVar) {
                throw th;
            }
        }
        return aVar;
    }
}
