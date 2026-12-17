package sd;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public interface c {
    default Object a(Class cls) {
        return f(q.a(cls));
    }

    default Set b(q qVar) {
        return (Set) e(qVar).get();
    }

    o c(q qVar);

    default jf.b d(Class cls) {
        return g(q.a(cls));
    }

    jf.b e(q qVar);

    default Object f(q qVar) {
        jf.b bVarG = g(qVar);
        if (bVarG == null) {
            return null;
        }
        return bVarG.get();
    }

    jf.b g(q qVar);

    default o h(Class cls) {
        return c(q.a(cls));
    }
}
