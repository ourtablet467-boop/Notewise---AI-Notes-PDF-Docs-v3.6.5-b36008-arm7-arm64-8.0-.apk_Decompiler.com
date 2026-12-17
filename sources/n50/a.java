package n50;

import java.lang.reflect.InvocationTargetException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CompletionHandlerException;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends q1 implements t40.c, c0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t40.i f29772d;

    public a(t40.i iVar, boolean z5, boolean z11) {
        super(z11);
        if (z5) {
            D((f1) iVar.get(a0.f29774c));
        }
        this.f29772d = iVar.plus(this);
    }

    @Override // n50.q1
    public final void C(CompletionHandlerException completionHandlerException) throws IllegalAccessException, InvocationTargetException {
        e0.p(completionHandlerException, this.f29772d);
    }

    @Override // n50.q1
    public final void N(Object obj) {
        if (!(obj instanceof w)) {
            X(obj);
        } else {
            w wVar = (w) obj;
            W(wVar.f29888a, w.f29887b.get(wVar) != 0);
        }
    }

    public final void Y(d0 d0Var, a aVar, d50.b bVar) {
        int iOrdinal = d0Var.ordinal();
        o40.w wVar = o40.w.f31517a;
        if (iOrdinal == 0) {
            try {
                s50.f.g(wVar, oa.w0.b(oa.w0.a(bVar, aVar, this)));
                return;
            } catch (Throwable th2) {
                resumeWith(sc.a(th2));
                throw th2;
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                Intrinsics.checkNotNullParameter(bVar, "<this>");
                Intrinsics.checkNotNullParameter(this, "completion");
                oa.w0.b(oa.w0.a(bVar, aVar, this)).resumeWith(wVar);
                return;
            }
            if (iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Intrinsics.checkNotNullParameter(this, "completion");
            try {
                t40.i iVar = this.f29772d;
                Object objK = s50.f.k(iVar, null);
                try {
                    Intrinsics.checkNotNullParameter(this, "frame");
                    Object objC = !(bVar instanceof v40.a) ? oa.w0.c(bVar, aVar, this) : ((d50.b) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bVar, 2)).invoke(aVar, this);
                    s50.f.f(iVar, objK);
                    if (objC != u40.a.f40975b) {
                        resumeWith(objC);
                    }
                } catch (Throwable th3) {
                    s50.f.f(iVar, objK);
                    throw th3;
                }
            } catch (Throwable th4) {
                resumeWith(sc.a(th4));
            }
        }
    }

    @Override // t40.c
    public final t40.i getContext() {
        return this.f29772d;
    }

    @Override // n50.q1
    public final String o() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // t40.c
    public final void resumeWith(Object obj) throws IllegalAccessException, InvocationTargetException {
        Throwable thA = o40.j.a(obj);
        if (thA != null) {
            obj = new w(thA, false);
        }
        Object objJ = J(obj);
        if (objJ == e0.f29804e) {
            return;
        }
        j(objJ);
    }

    @Override // n50.c0
    public final t40.i s() {
        return this.f29772d;
    }

    public void X(Object obj) {
    }

    public void W(Throwable th2, boolean z5) {
    }
}
