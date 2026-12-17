package n2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Thread f29686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0 f29687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f29688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet f29689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque f29690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque f29691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f29692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29693h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f29694i;

    public l(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.f29692g) {
            try {
                if (this.f29693h) {
                    return;
                }
                this.f29689d.add(new k(obj));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() {
        if (this.f29694i) {
            tc.b.q(Thread.currentThread() == this.f29686a);
        }
        ArrayDeque arrayDeque = this.f29691f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.f29688c != null) {
            a0 a0Var = this.f29687b;
            a0Var.getClass();
            Handler handler = a0Var.f29632a;
            if (!handler.hasMessages(1)) {
                z zVarA = a0Var.a(1);
                Message message = zVarA.f29747a;
                message.getClass();
                handler.sendMessageAtFrontOfQueue(message);
                zVarA.a();
            }
        }
        ArrayDeque arrayDeque2 = this.f29690e;
        boolean zIsEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (zIsEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    public final void c(int i11, i iVar) {
        if (this.f29694i) {
            tc.b.q(Thread.currentThread() == this.f29686a);
        }
        this.f29691f.add(new bf.d(new CopyOnWriteArraySet(this.f29689d), i11, iVar, 5));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void d() {
        if (this.f29694i) {
            tc.b.q(Thread.currentThread() == this.f29686a);
        }
        synchronized (this.f29692g) {
            try {
                this.f29693h = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        while (true) {
            for (k kVar : this.f29689d) {
                j jVar = this.f29688c;
                kVar.f29685d = true;
                if (jVar != null && kVar.f29684c) {
                    kVar.f29684c = false;
                    jVar.a(kVar.f29682a, kVar.f29683b.e());
                }
            }
            this.f29689d.clear();
            return;
        }
    }

    public final void e(int i11, i iVar) {
        c(i11, iVar);
        b();
    }

    public l(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, y yVar, j jVar, boolean z5) {
        this.f29686a = thread;
        this.f29689d = copyOnWriteArraySet;
        this.f29688c = jVar;
        this.f29692g = new Object();
        this.f29690e = new ArrayDeque();
        this.f29691f = new ArrayDeque();
        if (looper == null || yVar == null || jVar == null) {
            this.f29687b = null;
        } else {
            this.f29687b = yVar.a(looper, new h(this, 0));
        }
        this.f29694i = z5;
    }
}
