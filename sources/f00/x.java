package f00;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class x {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.ArrayList] */
    public static List f(Class cls, Iterable iterable, ClassLoader classLoader, i1 i1Var) {
        ?? Load;
        int i11 = 0;
        try {
            Class.forName("android.app.Application", false, classLoader);
            Load = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                Class cls2 = (Class) it.next();
                Object objNewInstance = null;
                try {
                    objNewInstance = cls2.asSubclass(cls).getConstructor(null).newInstance(null);
                } catch (ClassCastException unused) {
                } catch (Throwable th2) {
                    throw new ServiceConfigurationError(String.format("Provider %s could not be instantiated %s", cls2.getName(), th2), th2);
                }
                if (objNewInstance != null) {
                    Load.add(objNewInstance);
                }
            }
        } catch (Exception unused2) {
            ServiceLoader serviceLoaderLoad = ServiceLoader.load(cls, classLoader);
            Load = !serviceLoaderLoad.iterator().hasNext() ? ServiceLoader.load(cls) : serviceLoaderLoad;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : Load) {
            if (i1Var.c(obj)) {
                arrayList.add(obj);
            }
        }
        Collections.sort(arrayList, Collections.reverseOrder(new h1(i1Var, i11)));
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    public t a() {
        boolean z5;
        List listB = b();
        if (listB != null) {
            z5 = listB.size() == 1;
        }
        tc.b.o(listB, "%s does not have exactly one group", z5);
        return (t) listB.get(0);
    }

    public abstract List b();

    public abstract b c();

    public abstract e d();

    public abstract Object e();

    public abstract void g(k1 k1Var, y0 y0Var);

    public abstract void h(k1 k1Var);

    public abstract void j(Object obj);

    public abstract void l(c1 c1Var);

    public abstract void m();

    public abstract void n();

    public abstract void o(l0 l0Var);

    public abstract void p(List list);

    public void k() {
    }

    public void i(y0 y0Var) {
    }
}
