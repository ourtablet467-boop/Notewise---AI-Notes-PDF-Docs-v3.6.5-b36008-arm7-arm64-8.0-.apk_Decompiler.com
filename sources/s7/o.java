package s7;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o extends cg.g {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // cg.g
    public final void c(Object obj, Object obj2) {
        p pVar = (p) obj;
        pVar.getClass();
        ArrayDeque arrayDeque = p.f39040b;
        synchronized (arrayDeque) {
            arrayDeque.offer(pVar);
        }
    }
}
