package s50;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.DiagnosticCoroutineContextException;
import kotlinx.coroutines.internal.ExceptionSuccessfullyProcessed;
import n50.a0;
import n50.f1;
import n50.f2;
import n50.x0;
import n50.z1;
import na.qc;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g60.v f38952a = new g60.v("UNDEFINED", 4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g60.v f38953b = new g60.v("REUSABLE_CLAIMED", 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g60.v f38954c = new g60.v("NO_THREAD_ELEMENTS", 4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g1.j f38955d = new g1.j(5);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g1.j f38956e = new g1.j(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g1.j f38957f = new g1.j(7);

    public static final void a(int i11) {
        if (i11 < 1) {
            throw new IllegalArgumentException(n2.q.g(i11, "Expected positive parallelism level, but got ").toString());
        }
    }

    public static final t b(Object obj) {
        if (obj == a.f38942a) {
            throw new IllegalStateException("Does not contain segment");
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (t) obj;
    }

    public static final void c(Throwable th2, t40.i iVar) {
        Throwable runtimeException;
        Iterator it = d.f38946a.iterator();
        while (it.hasNext()) {
            try {
                ((o50.b) it.next()).j(th2);
            } catch (ExceptionSuccessfullyProcessed unused) {
                return;
            } catch (Throwable th3) {
                if (th2 == th3) {
                    runtimeException = th2;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                    qc.a(runtimeException, th2);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            qc.a(th2, new DiagnosticCoroutineContextException(iVar));
        } catch (Throwable unused2) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
    }

    public static final boolean d(Object obj) {
        return obj == a.f38942a;
    }

    public static final Object e(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void f(t40.i iVar, Object obj) {
        if (obj == f38954c) {
            return;
        }
        if (!(obj instanceof z)) {
            Object objFold = iVar.fold(null, f38956e);
            Intrinsics.checkNotNull(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            ((w) objFold).a(obj);
            return;
        }
        z zVar = (z) obj;
        w[] wVarArr = zVar.f38996c;
        int length = wVarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i11 = length - 1;
            w wVar = wVarArr[length];
            Intrinsics.checkNotNull(wVar);
            wVar.a(zVar.f38995b[length]);
            if (i11 < 0) {
                return;
            } else {
                length = i11;
            }
        }
    }

    public static final void g(Object obj, t40.c cVar) {
        if (!(cVar instanceof e)) {
            cVar.resumeWith(obj);
            return;
        }
        e eVar = (e) cVar;
        n50.z zVar = eVar.f38948e;
        v40.c cVar2 = eVar.f38949f;
        Throwable thA = o40.j.a(obj);
        Object wVar = thA == null ? obj : new n50.w(thA, false);
        if (zVar.s(cVar2.getContext())) {
            eVar.f38950g = wVar;
            eVar.f29844d = 1;
            zVar.j(cVar2.getContext(), eVar);
            return;
        }
        x0 x0VarA = z1.a();
        if (x0VarA.f29893d >= 4294967296L) {
            eVar.f38950g = wVar;
            eVar.f29844d = 1;
            x0VarA.z(eVar);
            return;
        }
        x0VarA.D(true);
        try {
            f1 f1Var = (f1) cVar2.getContext().get(a0.f29774c);
            if (f1Var == null || f1Var.isActive()) {
                Object obj2 = eVar.f38951h;
                t40.i context = cVar2.getContext();
                Object objK = k(context, obj2);
                f2 f2VarC = objK != f38954c ? n50.x.c(cVar2, context, objK) : null;
                try {
                    cVar2.resumeWith(obj);
                    if (f2VarC == null || f2VarC.Z()) {
                        f(context, objK);
                    }
                } catch (Throwable th2) {
                    if (f2VarC == null || f2VarC.Z()) {
                        f(context, objK);
                    }
                    throw th2;
                }
            } else {
                eVar.resumeWith(sc.a(f1Var.getCancellationException()));
            }
            while (x0VarA.C0()) {
            }
        } catch (Throwable th3) {
            try {
                eVar.i(th3);
            } finally {
                x0VarA.w(true);
            }
        }
    }

    public static final long h(long j11, long j12, long j13, String str) {
        String property;
        int i11 = v.f38987a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j11;
        }
        Long lQ = k50.r.Q(property);
        if (lQ == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lQ.longValue();
        if (j12 <= jLongValue && jLongValue <= j13) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j12 + ".." + j13 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int i(int i11, int i12, String str) {
        return (int) h(i11, 1, (i12 & 8) != 0 ? Integer.MAX_VALUE : 2097150, str);
    }

    public static final Object j(t40.i iVar) {
        Object objFold = iVar.fold(0, f38955d);
        Intrinsics.checkNotNull(objFold);
        return objFold;
    }

    public static final Object k(t40.i iVar, Object obj) {
        if (obj == null) {
            obj = j(iVar);
        }
        if (obj == 0) {
            return f38954c;
        }
        if (obj instanceof Integer) {
            return iVar.fold(new z(((Number) obj).intValue(), iVar), f38957f);
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((w) obj).b(iVar);
    }
}
