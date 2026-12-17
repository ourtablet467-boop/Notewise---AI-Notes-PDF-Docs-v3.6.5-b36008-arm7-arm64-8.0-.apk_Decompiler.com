package yg;

import java.util.ArrayDeque;
import java.util.Deque;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f46386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f46387c;

    public /* synthetic */ n(int i11, Runnable runnable) {
        this.f46386b = i11;
        this.f46387c = runnable;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46386b) {
            case 0:
                Deque deque = (Deque) h.f46365c.get();
                e0.g(deque);
                Runnable runnable = this.f46387c;
                deque.add(runnable);
                if (deque.size() <= 1) {
                    do {
                        runnable.run();
                        deque.removeFirst();
                        runnable = (Runnable) deque.peekFirst();
                    } while (runnable != null);
                }
                break;
            default:
                h.f46365c.set(new ArrayDeque());
                this.f46387c.run();
                break;
        }
    }
}
