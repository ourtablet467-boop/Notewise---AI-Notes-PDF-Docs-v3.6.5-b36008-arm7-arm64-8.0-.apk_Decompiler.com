package f00;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f18861a = Logger.getLogger(p.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f18862b = new p();

    public static p b() {
        ((o1) n.f18849a).getClass();
        p pVar = (p) o1.f18860b.get();
        p pVar2 = f18862b;
        if (pVar == null) {
            pVar = pVar2;
        }
        return pVar == null ? pVar2 : pVar;
    }

    public final p a() {
        ((o1) n.f18849a).getClass();
        ThreadLocal threadLocal = o1.f18860b;
        p pVar = (p) threadLocal.get();
        p pVar2 = f18862b;
        if (pVar == null) {
            pVar = pVar2;
        }
        threadLocal.set(this);
        return pVar == null ? pVar2 : pVar;
    }

    public final void c(p pVar) {
        if (pVar == null) {
            throw new NullPointerException("toAttach");
        }
        o1 o1Var = (o1) n.f18849a;
        ThreadLocal threadLocal = o1.f18860b;
        o1Var.getClass();
        p pVar2 = (p) threadLocal.get();
        p pVar3 = f18862b;
        if (pVar2 == null) {
            pVar2 = pVar3;
        }
        if (pVar2 != this) {
            o1.f18859a.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
        }
        if (pVar != pVar3) {
            threadLocal.set(pVar);
        } else {
            threadLocal.set(null);
        }
    }
}
