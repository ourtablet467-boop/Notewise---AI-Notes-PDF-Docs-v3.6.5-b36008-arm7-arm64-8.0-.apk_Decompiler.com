package n2;

import android.content.Context;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static p f29699f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f29700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f29701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f29702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29704e;

    public p(Context context) {
        Executor executorI = a.i();
        this.f29700a = executorI;
        this.f29701b = new CopyOnWriteArrayList();
        this.f29702c = new Object();
        this.f29703d = 0;
        executorI.execute(new mw.c(2, this, context));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized p a(Context context) {
        try {
            if (f29699f == null) {
                f29699f = new p(context);
            }
        } finally {
        }
        return f29699f;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int b() {
        int i11;
        synchronized (this.f29702c) {
            i11 = this.f29703d;
        }
        return i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void c(int i11) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f29701b;
        Iterator it = copyOnWriteArrayList.iterator();
        loop0: while (true) {
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                o oVar = (o) it.next();
                if (oVar.f29696a.get() == null) {
                    copyOnWriteArrayList.remove(oVar);
                }
            }
        }
        synchronized (this.f29702c) {
            try {
                if (this.f29704e && this.f29703d == i11) {
                    return;
                }
                this.f29704e = true;
                this.f29703d = i11;
                for (o oVar2 : this.f29701b) {
                    oVar2.f29697b.execute(new h3.b(oVar2, 28));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
