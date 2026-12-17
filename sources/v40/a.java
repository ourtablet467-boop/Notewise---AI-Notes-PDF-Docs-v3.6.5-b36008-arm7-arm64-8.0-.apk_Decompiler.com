package v40;

import com.huawei.hms.network.embedded.c4;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import ko.e0;
import kotlin.jvm.internal.Intrinsics;
import na.sc;
import o40.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements t40.c, d, Serializable {
    private final t40.c<Object> completion;

    public a(t40.c cVar) {
        this.completion = cVar;
    }

    public t40.c<w> create(t40.c<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public d getCallerFrame() {
        t40.c<Object> cVar = this.completion;
        if (cVar instanceof d) {
            return (d) cVar;
        }
        return null;
    }

    public final t40.c<Object> getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int iIntValue;
        String strC;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        Intrinsics.checkNotNullParameter(this, "<this>");
        e eVar = (e) getClass().getAnnotation(e.class);
        String str = null;
        if (eVar == null || eVar.v() < 1) {
            return null;
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i11 = iIntValue >= 0 ? eVar.l()[iIntValue] : -1;
        Intrinsics.checkNotNullParameter(this, "continuation");
        e0 e0Var = f.f42149b;
        e0 e0Var2 = f.f42148a;
        if (e0Var == null) {
            try {
                e0 e0Var3 = new e0(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod(DiagnosticsEntry.NAME_KEY, null));
                f.f42149b = e0Var3;
                e0Var = e0Var3;
            } catch (Exception unused2) {
                f.f42149b = e0Var2;
                e0Var = e0Var2;
            }
        }
        if (e0Var != e0Var2 && (method = (Method) e0Var.f26560b) != null && (objInvoke = method.invoke(getClass(), null)) != null && (method2 = (Method) e0Var.f26561c) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = (Method) e0Var.f26562d;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strC = eVar.c();
        } else {
            strC = str + c4.f11942n + eVar.c();
        }
        return new StackTraceElement(strC, eVar.m(), eVar.f(), i11);
    }

    public abstract Object invokeSuspend(Object obj);

    @Override // t40.c
    public final void resumeWith(Object obj) {
        t40.c<Object> frame = this;
        while (true) {
            Intrinsics.checkNotNullParameter(frame, "frame");
            a aVar = (a) frame;
            t40.c<Object> cVar = aVar.completion;
            Intrinsics.checkNotNull(cVar);
            try {
                obj = aVar.invokeSuspend(obj);
                if (obj == u40.a.f40975b) {
                    return;
                }
            } catch (Throwable th2) {
                obj = sc.a(th2);
            }
            aVar.releaseIntercepted();
            if (!(cVar instanceof a)) {
                cVar.resumeWith(obj);
                return;
            }
            frame = cVar;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb2.append(stackTraceElement);
        return sb2.toString();
    }

    public t40.c<w> create(Object obj, t40.c<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
