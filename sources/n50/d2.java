package n50;

import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.TimeoutCancellationException;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d2 {
    public static final Object a(b2 b2Var, d50.b bVar) throws Throwable {
        Object wVar;
        Object objJ;
        e0.q(b2Var, new q0(e0.l(b2Var.f38983e.getContext()).i(b2Var.f29783f, b2Var, b2Var.f29772d), 0));
        try {
            wVar = !(bVar instanceof v40.a) ? oa.w0.c(bVar, b2Var, b2Var) : ((d50.b) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bVar, 2)).invoke(b2Var, b2Var);
        } catch (Throwable th2) {
            wVar = new w(th2, false);
        }
        u40.a aVar = u40.a.f40975b;
        if (wVar == aVar || (objJ = b2Var.J(wVar)) == e0.f29804e) {
            return aVar;
        }
        if (objJ instanceof w) {
            Throwable th3 = ((w) objJ).f29888a;
            if (!(th3 instanceof TimeoutCancellationException) || ((TimeoutCancellationException) th3).f26654b != b2Var) {
                throw th3;
            }
            if (wVar instanceof w) {
                throw ((w) wVar).f29888a;
            }
        } else {
            wVar = e0.A(objJ);
        }
        return wVar;
    }

    public static final Object b(long j11, d50.b bVar, v40.c frame) {
        if (j11 <= 0) {
            throw new TimeoutCancellationException("Timed out immediately", null);
        }
        Object objA = a(new b2(j11, frame), bVar);
        if (objA == u40.a.f40975b) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0069 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, n50.b2] */
    public static final Object c(long j11, d50.b bVar, t40.c cVar) throws Throwable {
        c2 frame;
        Ref.ObjectRef objectRef;
        if (cVar instanceof c2) {
            frame = (c2) cVar;
            int i11 = frame.f29790d;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                frame.f29790d = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                frame = new c2(cVar);
            }
        } else {
            frame = new c2(cVar);
        }
        Object obj = frame.f29789c;
        u40.a aVar = u40.a.f40975b;
        int i12 = frame.f29790d;
        if (i12 == 0) {
            sc.b(obj);
            if (j11 <= 0) {
                return null;
            }
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                frame.f29788b = objectRef2;
                frame.f29790d = 1;
                ?? b2Var = new b2(j11, frame);
                objectRef2.element = b2Var;
                Object objA = a(b2Var, bVar);
                if (objA == aVar) {
                    try {
                        Intrinsics.checkNotNullParameter(frame, "frame");
                    } catch (TimeoutCancellationException e10) {
                        e = e10;
                        objectRef = objectRef2;
                        if (e.f26654b == objectRef.element) {
                            return null;
                        }
                        throw e;
                    }
                }
                return objA == aVar ? aVar : objA;
            } catch (TimeoutCancellationException e11) {
                e = e11;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = frame.f29788b;
            try {
                sc.b(obj);
                return obj;
            } catch (TimeoutCancellationException e12) {
                e = e12;
            }
        }
        if (e.f26654b == objectRef.element) {
            return null;
        }
        throw e;
    }
}
