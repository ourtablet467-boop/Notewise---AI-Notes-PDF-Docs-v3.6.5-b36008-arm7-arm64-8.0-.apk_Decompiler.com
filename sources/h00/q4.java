package h00;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class q4 implements Executor {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Logger f21365d = Logger.getLogger(q4.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f21366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayDeque f21367c;

    public final void b() {
        while (true) {
            Runnable runnable = (Runnable) this.f21367c.poll();
            if (runnable == null) {
                return;
            }
            try {
                runnable.run();
            } catch (Throwable th2) {
                f21365d.log(Level.SEVERE, "Exception while executing runnable " + runnable, th2);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        tc.b.k(runnable, "'task' must not be null.");
        if (this.f21366b) {
            if (this.f21367c == null) {
                this.f21367c = new ArrayDeque(4);
            }
            this.f21367c.add(runnable);
            return;
        }
        this.f21366b = true;
        try {
            runnable.run();
            if (this.f21367c != null) {
                b();
            }
            this.f21366b = false;
        } catch (Throwable th2) {
            try {
                f21365d.log(Level.SEVERE, "Exception while executing runnable " + runnable, th2);
            } finally {
                if (this.f21367c != null) {
                    b();
                }
                this.f21366b = false;
            }
        }
    }
}
