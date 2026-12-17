package sd;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k implements qe.c, qe.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f39269a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayDeque f39270b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f39271c;

    public k(Executor executor) {
        this.f39271c = executor;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized void a(Executor executor, qe.a aVar) {
        try {
            executor.getClass();
            if (!this.f39269a.containsKey(dd.b.class)) {
                this.f39269a.put(dd.b.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f39269a.get(dd.b.class)).put(aVar, executor);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
