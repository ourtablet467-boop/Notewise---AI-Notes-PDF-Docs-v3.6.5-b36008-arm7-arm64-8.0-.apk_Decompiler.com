package s1;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class l1 {
    public static boolean i(List list) {
        return list == null || list.isEmpty();
    }

    public abstract void a(View view, Object obj);

    public abstract void b(Object obj, ArrayList arrayList);

    public void c(Object obj) {
    }

    public void d(Object obj, mw.c cVar) {
    }

    public abstract void e(ViewGroup viewGroup, Object obj);

    public abstract boolean f(Object obj);

    public abstract Object g(Object obj);

    public Object h(ViewGroup viewGroup, Object obj) {
        return null;
    }

    public abstract boolean j();

    public abstract boolean k(Object obj);

    public abstract Object l(Object obj, Object obj2);

    public abstract Object m(Object obj, Object obj2);

    public abstract void n(Object obj, View view, ArrayList arrayList);

    public abstract void o(Object obj, Object obj2, ArrayList arrayList);

    public void p(Object obj, float f10) {
    }

    public abstract void q(Object obj);

    public void r(Object obj, j00.b bVar, np.b bVar2, Runnable runnable) {
        ((k) runnable).run();
    }

    public abstract void s(c0 c0Var, Object obj, j00.b bVar, Runnable runnable);

    public abstract void t(ArrayList arrayList, ArrayList arrayList2);
}
