package s7;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayDeque f39040b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f39041a;

    static {
        char[] cArr = i8.l.f23179a;
        f39040b = new ArrayDeque(0);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static p a(Object obj) {
        p pVar;
        ArrayDeque arrayDeque = f39040b;
        synchronized (arrayDeque) {
            try {
                pVar = (p) arrayDeque.poll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (pVar == null) {
            pVar = new p();
        }
        pVar.f39041a = obj;
        return pVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof p) && this.f39041a.equals(((p) obj).f39041a);
    }

    public final int hashCode() {
        return this.f39041a.hashCode();
    }
}
