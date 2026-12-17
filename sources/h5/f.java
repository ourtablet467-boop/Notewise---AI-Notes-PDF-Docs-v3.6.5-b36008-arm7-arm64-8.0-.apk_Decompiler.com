package h5;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class f extends k0 {
    public abstract void u(r5.j jVar, Object obj);

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void v(List entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        r5.j jVarA = a();
        try {
            Iterator it = entities.iterator();
            while (it.hasNext()) {
                u(jVarA, it.next());
                jVarA.s();
            }
            p(jVarA);
        } catch (Throwable th2) {
            p(jVarA);
            throw th2;
        }
    }
}
