package q7;

import i8.l;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f36663a;

    public c(int i11) {
        switch (i11) {
            case 1:
                char[] cArr = l.f23179a;
                this.f36663a = new ArrayDeque(0);
                break;
            default:
                this.f36663a = new ArrayDeque();
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void a(k7.c cVar) {
        try {
            cVar.f25881b = null;
            cVar.f25882c = null;
            this.f36663a.offer(cVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
