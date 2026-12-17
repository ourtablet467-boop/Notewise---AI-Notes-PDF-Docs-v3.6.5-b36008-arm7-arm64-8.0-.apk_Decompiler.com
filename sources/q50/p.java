package q50;

import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.IntCompanionObject;
import na.qc;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class p {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(p0 p0Var, g1.q qVar, Throwable th2, v40.c cVar) throws IllegalAccessException, InvocationTargetException {
        k kVar;
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i11 = kVar.f36562d;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                kVar.f36562d = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                kVar = new k(cVar);
            }
        } else {
            kVar = new k(cVar);
        }
        Object obj = kVar.f36561c;
        Object obj2 = u40.a.f40975b;
        int i12 = kVar.f36562d;
        try {
            if (i12 == 0) {
                sc.b(obj);
                kVar.f36560b = th2;
                kVar.f36562d = 1;
                if (qVar.invoke(p0Var, th2, kVar) == obj2) {
                    return obj2;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th2 = kVar.f36560b;
                sc.b(obj);
            }
            return o40.w.f31517a;
        } catch (Throwable th3) {
            if (th2 != null && th2 != th3) {
                qc.a(th3, th2);
            }
            throw th3;
        }
    }
}
